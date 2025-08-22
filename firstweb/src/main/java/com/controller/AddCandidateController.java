package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.DAO.CandidateDAO;
import com.DAO.ConstituencyDAO;
import com.DTO.Candidate;
import com.DTO.Constituency;

/**
 * Servlet implementation class AddCandidateController
 * 
 * This controller handles the "Add Candidate" functionality.
 * It supports:
 *  - doGet(): Displaying the Add Candidate form along with list of constituencies
 *  - doPost(): Handling form submission, saving candidate details into DB
 */
@WebServlet("/AddCandidateController")
public class AddCandidateController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles GET request
     * This is usually called when admin wants to open "Add Candidate" page.
     * It fetches the list of constituencies from DB and forwards it to JSP.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // DAO call to get all constituencies from DB
        ConstituencyDAO dao = new ConstituencyDAO();
        List<Constituency> constituencyList = dao.getAllConstituencies();

        // Store list in request scope so JSP can display it in dropdown
        request.setAttribute("constituencyList", constituencyList);

        // Forward to AddCandidate.jsp to render form
        RequestDispatcher rd = request.getRequestDispatcher("AddCandidate.jsp");
        rd.forward(request, response);
    }

    /**
     * Handles POST request
     * This is triggered when admin submits the "Add Candidate" form.
     * It collects form data, validates, saves candidate, and links to constituency.
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Collect form data
        String cname = request.getParameter("cname");
        String password = request.getParameter("password");
        String party = request.getParameter("party");
        String email = request.getParameter("email");
        String phonenumber = request.getParameter("phonenumber");
        int constituencyid = Integer.parseInt(request.getParameter("constituencyid"));

        CandidateDAO dao = new CandidateDAO();

        // 2. Validation → check if candidate with same email already exists
        if (dao.candidateExists(email)) {
            request.setAttribute("error", "Candidate with this email already exists.");
            doGet(request, response); // Reload form with error
            return;
        }

        // 3. Create Candidate DTO object and set values
        Candidate c = new Candidate();
        c.setCname(cname);
        c.setPassword(password);
        c.setParty(party);
        c.setEmail(email);
        c.setPhonenumber(phonenumber);

        // 4. Insert candidate into DB and get generated candidate ID
        int candidateid = dao.addCandidateAndGetId(c);
        System.out.println("Candidate ID returned: " + candidateid);

        // 5. If candidate inserted successfully
        if (candidateid > 0) {

            // Link candidate with selected constituency
            String status = dao.linkCandidateToConstituency(candidateid, constituencyid);

            // If linking is successful, redirect to admin dashboard
            if ("success".equals(status)) {
                response.sendRedirect("admin_dashboard.jsp?msg=success");
            } else {
                // Candidate added but linking failed
                request.setAttribute("error", "Candidate added but failed to link to constituency");
                doGet(request, response);
            }
        } else {
            // Candidate insertion failed
            request.setAttribute("error", "Failed to add candidate");
            doGet(request, response);
        }
    }
}

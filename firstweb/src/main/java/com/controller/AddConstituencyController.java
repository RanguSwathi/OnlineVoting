package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.DAO.ConstituencyDAO;
import com.DTO.Constituency;

/**
 * Controller to handle adding a new Constituency.
 * 
 * Steps:
 * 1. Collect constituency name from request
 * 2. Save constituency using DAO
 * 3. Redirect to admin dashboard if success, otherwise show AddConstituency.jsp again
 */
@WebServlet("/AddConstituencyController")
public class AddConstituencyController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles POST request from AddConstituency.jsp form
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get constituency name from form input
        String constituencyname = request.getParameter("constituencyname");
        
        // 2. Create DTO object and set name
        Constituency c = new Constituency();
        c.setConstituencyname(constituencyname);
        
        // 3. Call DAO to insert constituency
        ConstituencyDAO dao = new ConstituencyDAO();
        String status = dao.addConstituency(c);
        
        // 4. Redirect/Forward based on success or failure
        if (status.equals("success")) {
            request.setAttribute("msg", "Constituency was added");
            RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
            rd.forward(request, response);
        } else {
            RequestDispatcher rd = request.getRequestDispatcher("AddConstituency.jsp");
            rd.forward(request, response);
        }
    }
}

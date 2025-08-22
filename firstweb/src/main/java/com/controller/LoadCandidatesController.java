package com.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import java.io.IOException;
import java.util.List;

import com.DAO.CandidateDAO;
import com.DTO.Candidate;
import com.DTO.User;

/**
 * Controller to load all candidates for voting.
 */
@WebServlet("/LoadCandidatesController")
public class LoadCandidatesController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles GET request to fetch all candidates.
     * Forwards the list of candidates to CastVote.jsp.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User u = (User) (session != null ? session.getAttribute("userObj") : null);
        if (u == null) {
            response.sendRedirect("user_login.jsp");
            return;
        }

        int userConstituency = u.getConstituencyid();
        CandidateDAO dao = new CandidateDAO();
        List<Candidate> candidates = dao.getCandidatesByConstituency(userConstituency);

        request.setAttribute("candidates", candidates);
        RequestDispatcher rd = request.getRequestDispatcher("CastVote.jsp");
        rd.forward(request, response);
    }

}

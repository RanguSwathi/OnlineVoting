package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import com.DAO.CandidateDAO;
import com.DTO.Candidate;

/**
 * Controller to fetch and display all candidates.
 * This servlet is restricted to admin users only.
 */
@WebServlet("/ViewCandidatesController")
public class ViewCandidatesController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles GET request for admin to view all candidates.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Get existing session, do not create a new one
        HttpSession session = request.getSession(false);

        // If no session or admin not logged in, redirect to login page
        if (session == null || session.getAttribute("adminname") == null) {
            RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
            rd.forward(request, response);
            return;
        }

        // Fetch candidates from DB using DAO
        CandidateDAO dao = new CandidateDAO();
        List<Candidate> candidates = dao.getAllCandidates();

        // Store candidates in request attribute
        request.setAttribute("candidateList", candidates);

        // Forward request to JSP to display candidates
        RequestDispatcher rd = request.getRequestDispatcher("ViewCandidates.jsp");
        rd.forward(request, response);
    }

    /**
     * Handles POST request (simply delegates to doGet).
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}

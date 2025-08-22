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
import java.util.Map;

import com.DAO.UserVoteDAO;

/**
 * Controller for Admin to view election results
 * 
 * Steps:
 * 1. Verify admin session
 * 2. Fetch candidate results from DAO
 * 3. Forward results to ViewResults.jsp
 */
@WebServlet("/AdminViewResultController")
public class AdminViewResultController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Check if admin session exists
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminname") == null) {
            request.setAttribute("error", "Session expired. Please login again.");
            RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
            rd.forward(request, response);
            return;
        }

        // 2. Fetch voting results (list of candidates with vote counts)
        UserVoteDAO dao = new UserVoteDAO();
        List<Map<String, String>> results = dao.getCandidateResults();

        // 3. Store results in request and forward to JSP
        request.setAttribute("results", results);
        RequestDispatcher rd = request.getRequestDispatcher("ViewResults.jsp");
        rd.forward(request, response);
    }
}

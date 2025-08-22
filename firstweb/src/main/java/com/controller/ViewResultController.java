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
import com.DTO.User;

/**
 * Controller to view election results.
 * Both admin and users can access results:
 *   - Admins: can view anytime
 *   - Users: only after voting
 */
@WebServlet("/ViewResultController")
public class ViewResultController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles both GET/POST requests.
     */
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get existing session
        HttpSession session = request.getSession(false);

        // If no session, redirect to login
        if (session == null) {
            redirectToLogin(request, response, "Session expired. Please login again.");
            return;
        }

        // Retrieve user/admin objects from session
        Object userObj = session.getAttribute("userObj");
        Object adminObj = session.getAttribute("adminObj");

        // If neither user nor admin logged in
        if (userObj == null && adminObj == null) {
            redirectToLogin(request, response, "Please login to view results.");
            return;
        }

        // DAO fetch results from DB
        UserVoteDAO dao = new UserVoteDAO();
        List<Map<String, String>> results = dao.getCandidateResults();

        if (adminObj != null) {
            // Admin can always view results
            request.setAttribute("results", results);
            forwardToResults(request, response);
        } else {
            // For users: only allow after voting
            User user = (User) userObj;
            boolean hasVoted = dao.hasAlreadyVoted(user.getUserid());

            if (hasVoted) {
                request.setAttribute("results", results);
                forwardToResults(request, response);
            } else {
                request.setAttribute("error", "You can only view results after voting.");
                RequestDispatcher rd = request.getRequestDispatcher("user_dashboard.jsp");
                rd.forward(request, response);
            }
        }
    }

    /** Forward results to JSP */
    private void forwardToResults(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        RequestDispatcher rd = request.getRequestDispatcher("ViewResults.jsp");
        rd.forward(request, response);
    }

    /** Redirect to login with error message */
    private void redirectToLogin(HttpServletRequest request, HttpServletResponse response, String message)
            throws ServletException, IOException {
        request.setAttribute("error", message);
        RequestDispatcher rd = request.getRequestDispatcher("user_login.jsp");
        rd.forward(request, response);
    }
}

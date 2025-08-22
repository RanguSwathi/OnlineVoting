package com.controller;

import java.io.IOException;
import java.util.List;

import com.DAO.UserDAO;
import com.DTO.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Controller to fetch and display all users.
 * Used by admin to manage users.
 */
@WebServlet("/ViewUsersController")
public class ViewUsersController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles GET request to fetch and show all users.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // DAO to fetch users from DB
        UserDAO dao = new UserDAO();
        List<User> list = dao.viewAllUsers();

        // Store list in request attribute for JSP
        request.setAttribute("userList", list);

        // Forward request to JSP for display
        RequestDispatcher rd = request.getRequestDispatcher("viewUsers.jsp");
        rd.forward(request, response);
    }

    /**
     * Handles POST request (delegates to doGet).
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}

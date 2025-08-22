package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.DAO.AdminDAO;
import com.DTO.Admin;

/**
 * Controller for Admin Login
 * 
 * Steps:
 * 1. Collect adminname and password from form
 * 2. Validate admin using DAO
 * 3. If valid, fetch Admin object and store in session
 * 4. Redirect to admin dashboard, otherwise show error on login page
 */
@WebServlet("/AdminLoginController")
public class AdminLoginController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Get login credentials from request
        String adminname = request.getParameter("adminname");
        String password = request.getParameter("password");

        AdminDAO dao = new AdminDAO();
        
        // 2. Validate credentials
        boolean status = dao.validateAdmin(adminname, password);

        if (status) {
            // 3. Fetch full admin object from DB
            Admin adminObj = dao.getAdminByName(adminname);

            // 4. Store details in session
            HttpSession session = request.getSession();
            session.setAttribute("adminObj", adminObj);   // Full object
            session.setAttribute("adminname", adminname); // Optional

            // Redirect to dashboard
            RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
            rd.forward(request, response);
        } else {
            // If login fails, show error message
            request.setAttribute("error", "Invalid credentials");
            RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
            rd.forward(request, response);
        }
    }
}

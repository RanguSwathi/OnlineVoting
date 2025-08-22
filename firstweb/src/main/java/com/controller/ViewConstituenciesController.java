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

import com.DAO.ConstituencyDAO;
import com.DTO.Constituency;

/**
 * Controller to fetch and display all constituencies.
 * Restricted to admin users only.
 */
@WebServlet("/ViewConstituenciesController")
public class ViewConstituenciesController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Handles GET request for admin to view all constituencies.
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
      
        // Check if admin is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("adminname") == null) {
            RequestDispatcher rd = request.getRequestDispatcher("admin_login.jsp");
            rd.forward(request, response);
            return;
        }

        // DAO fetch all constituencies
        ConstituencyDAO dao = new ConstituencyDAO();
        List<Constituency> list = dao.getAllConstituencies();

        // Save list in request
        request.setAttribute("constituencyList", list);

        // Forward to JSP
        RequestDispatcher rd = request.getRequestDispatcher("ViewConstituencies.jsp");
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

package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

import com.DAO.ConstituencyDAO;
import com.DAO.UserDAO;
import com.DTO.Constituency;
import com.DTO.User;

@WebServlet("/UserRegisterController")
public class UserRegisterController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // ✅ Handles GET request (when user first opens registration page)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Load constituencies from DB
        ConstituencyDAO dao = new ConstituencyDAO();
        List<Constituency> list = dao.getAllConstituencies();

        // Set list to request
        request.setAttribute("constituencyList", list);

        // Forward to registration JSP
        RequestDispatcher rd = request.getRequestDispatcher("user_registration.jsp");
        rd.forward(request, response);
    }

    // ✅ Handles POST request (when user submits registration form)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Collect form inputs
        String voterid = request.getParameter("voterid");
        String fullname = request.getParameter("fullname");
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        int age = Integer.parseInt(request.getParameter("age"));
        String email = request.getParameter("email");
        String phonenumber = request.getParameter("phonenumber");
        int constituencyid = Integer.parseInt(request.getParameter("constituencyid"));

        // Create User object
        User u = new User();
        u.setVoterid(voterid);
        u.setFullname(fullname);
        u.setUsername(username);
        u.setPassword(password);
        u.setAge(age);
        u.setEmail(email);
        u.setPhonenumber(phonenumber);
        u.setConstituencyid(constituencyid);

        // Insert into DB
        UserDAO udao = new UserDAO();
        boolean status = udao.addUser(u);

        // Reload constituencies (so even on error, dropdown is populated)
        ConstituencyDAO dao = new ConstituencyDAO();
        List<Constituency> list = dao.getAllConstituencies();
        request.setAttribute("constituencyList", list);

        if (status) {
            // Success → Go to login
            RequestDispatcher rd = request.getRequestDispatcher("user_login.jsp");
            rd.forward(request, response);
        } else {
            // Fail → Stay on registration
            request.setAttribute("errorMessage", "Registration failed. Please try again!");
            RequestDispatcher rd = request.getRequestDispatcher("user_registration.jsp");
            rd.forward(request, response);
        }
    }
}

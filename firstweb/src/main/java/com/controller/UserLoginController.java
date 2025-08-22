package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.DAO.UserDAO;
import com.DTO.User;

/**
 * Servlet implementation class UserLoginController
 * This controller handles user login requests.
 */
@WebServlet("/UserLoginController")
public class UserLoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request for login.
	 * Validates user credentials and manages session.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get username and password from login form
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		
		// Create a temporary User object to hold login data
		User u = new User();
		u.setUsername(username);
		u.setPassword(password);
			
		// Use DAO to check if user credentials are valid
		UserDAO dao = new UserDAO();
		User user = dao.validateUser(username, password);

		if(user != null) {
			// If valid user -> create session and store user object
			HttpSession session = request.getSession();
			session.setAttribute("userObj", user);

			// Redirect user to dashboard
			RequestDispatcher rd = request.getRequestDispatcher("user_dashboard.jsp");
			rd.forward(request, response);
		} else {
			// If invalid credentials -> show error message
			HttpSession session = request.getSession();
			session.setAttribute("error", "Invalid username or password");

			// Redirect back to login page
			RequestDispatcher rd = request.getRequestDispatcher("user_login.jsp");
			rd.forward(request, response);
		}
	}
}

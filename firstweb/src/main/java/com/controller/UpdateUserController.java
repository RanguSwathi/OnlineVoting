package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.DAO.UserDAO;
import com.DTO.User;

/**
 * Controller to handle updating user details.
 */
@WebServlet("/UpdateUserController")
public class UpdateUserController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request to update user details.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Get user details from form
		String fullname = request.getParameter("fullname");
		String username = request.getParameter("username");
		String password = request.getParameter("password");
		String email = request.getParameter("email");
		int age = Integer.parseInt(request.getParameter("age"));
		String voterid = request.getParameter("voterid");
		String phonenumber = request.getParameter("phonenumber");
		
		// Populate DTO
		User u = new User();
		u.setFullname(fullname);
		u.setUsername(username);
		u.setPassword(password);
		u.setEmail(email);
		u.setAge(age);
		u.setVoterid(voterid);
		u.setPhonenumber(phonenumber);
		
		// Call DAO
		UserDAO dao = new UserDAO();
		boolean status = dao.updateUser(u);
		
		if(status) {
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("updateUser.jsp");
			rd.forward(request, response);
		}
	}
}

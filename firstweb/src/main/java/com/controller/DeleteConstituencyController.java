package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.DAO.ConstituencyDAO;
import com.DTO.Constituency;

/**
 * Controller to handle deleting a constituency from the system.
 */
@WebServlet("/DeleteConstituencyController")
public class DeleteConstituencyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request to delete a constituency.
	 * Expects "constituencyid" as a request parameter.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int constituencyid = Integer.parseInt(request.getParameter("constituencyid"));
		
		Constituency c = new Constituency();
		c.setConstituencyid(constituencyid);
		
		ConstituencyDAO dao = new ConstituencyDAO();
		String status = dao.deleteConstituency(constituencyid);
		
		if(status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		}
	}
}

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
 * Controller to handle updating constituency details.
 */
@WebServlet("/UpdateConstituencyController")
public class UpdateConstituencyController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request to update constituency details.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int constituencyid = Integer.parseInt(request.getParameter("constituencyid"));
		String constituencyname = request.getParameter("constituencyname");
		
		Constituency c = new Constituency();
		c.setConstituencyid(constituencyid);
		c.setConstituencyname(constituencyname);
		
		ConstituencyDAO dao = new ConstituencyDAO();
		String status = dao.updateConstituency(c);
		
		if(status.equals("success")) {
			request.setAttribute("msg", "Constituency updated successfully");
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("UpdateConstituency.jsp");
			rd.forward(request, response);
		}
	}
}

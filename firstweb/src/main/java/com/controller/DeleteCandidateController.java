package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.DAO.CandidateDAO;
import com.DTO.Candidate;

/**
 * Controller to handle deleting a candidate from the system.
 */
@WebServlet("/DeleteCandidateController")
public class DeleteCandidateController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request to delete a candidate.
	 * Expects "candidateid" as a request parameter.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Extract candidate ID from request
		int candidateid = Integer.parseInt(request.getParameter("candidateid"));
		
		// Create Candidate DTO
		Candidate c = new Candidate();
		c.setCandidateid(candidateid);
		
		// Call DAO layer to delete candidate
		CandidateDAO dao = new CandidateDAO();
		String status = dao.deleteCandidate(candidateid);
		
		// Redirect based on result
		if(status.equals("success")) {
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("DeleteCandidate.jsp");
			rd.forward(request, response);
		}
	}
}

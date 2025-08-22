package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

import com.DAO.CandidateDAO;
import com.DTO.Candidate;

/**
 * Controller to fetch and display all candidates.
 * This servlet does NOT check for session (used for public view).
 */
@WebServlet("/ViewAllCandidatesController")
public class ViewAllCandidatesController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request.
	 * Fetches all candidates from DB and forwards to JSP.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
	        throws ServletException, IOException {
		
		// DAO object to interact with DB
		CandidateDAO dao = new CandidateDAO();
		
		// Fetch all candidates from DB
		List<Candidate> candidateList = dao.getAllCandidates();
		
		// Store the list in request attribute for JSP
		request.setAttribute("candidateList", candidateList);
		
		// Forward request to JSP page for displaying candidates
		RequestDispatcher rd = request.getRequestDispatcher("ViewCandidates.jsp");
		rd.forward(request, response);
	}
}

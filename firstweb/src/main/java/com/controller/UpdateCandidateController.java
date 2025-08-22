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
 * Controller to handle updating candidate details.
 */
@WebServlet("/UpdateCandidateController")
public class UpdateCandidateController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * Handles POST request to update candidate details.
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// Extract candidate data from form
		int candidateid = Integer.parseInt(request.getParameter("candidateid"));
		String cname = request.getParameter("cname");
		String password = request.getParameter("password");
		String party = request.getParameter("party");
		String email = request.getParameter("email");
		String phonenumber = request.getParameter("phonenumber");
		
		// Populate DTO
		Candidate c = new Candidate();
		c.setCandidateid(candidateid);
		c.setCname(cname);
		c.setPassword(password);
		c.setParty(party);
		c.setEmail(email);
		c.setPhonenumber(phonenumber);
		
		// Call DAO to update
		CandidateDAO dao = new CandidateDAO();
		String status = dao.updateCandidate(c);
		
		if(status.equals("success")) {
			request.setAttribute("msg", "Candidate updated successfully");
			RequestDispatcher rd = request.getRequestDispatcher("admin_dashboard.jsp");
			rd.forward(request, response);
		} else {
			RequestDispatcher rd = request.getRequestDispatcher("UpdateCandidates.jsp");
			rd.forward(request, response);
		}
	}
}

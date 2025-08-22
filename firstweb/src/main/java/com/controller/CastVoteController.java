package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.DAO.CandidateDAO;
import com.DAO.UserVoteDAO;
import com.DTO.User;

@WebServlet("/CastVoteController")
public class CastVoteController extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // 1. Validate user session
        HttpSession session = request.getSession(false);
        User u = (User) (session != null ? session.getAttribute("userObj") : null);
        if (u == null) {
            response.sendRedirect("user_login.jsp");
            return;
        }

        int age = u.getAge();
        int userid = u.getUserid();
        int userConstituency = u.getConstituencyid();

        // 2. Check voting eligibility
        if (age < 18) {
            request.setAttribute("errorMsg", "You are not eligible to vote. Minimum age is 18.");
            request.getRequestDispatcher("user_dashboard.jsp").forward(request, response);
            return;
        }

        // 3. Get candidateId from form
        String candidateIdParam = request.getParameter("candidateId");
        if (candidateIdParam == null || candidateIdParam.isEmpty()) {
            request.setAttribute("errorMsg", "Please select a candidate.");
            response.sendRedirect("LoadCandidatesController");
            return;
        }

        int candidateId;
        try {
            candidateId = Integer.parseInt(candidateIdParam);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMsg", "Invalid candidate selection.");
            response.sendRedirect("LoadCandidatesController");
            return;
        }

        // 4. Get candidate mapping (csno + constituencyid)
        CandidateDAO candidateDao = new CandidateDAO();
        int candidateCsno = candidateDao.getCsnoByCandidateId(candidateId); 
        int candidateConstituency = candidateDao.getConstituencyIdByCandidateId(candidateId);

//        //System.out.println("DEBUG: candidateId=" + candidateId + 
//                           ", candidateCsno=" + candidateCsno + 
//                           ", candidateConstituency=" + candidateConstituency + 
//                           ", userConstituency=" + userConstituency);

        if (candidateCsno == 0 || candidateConstituency == 0) {
            request.setAttribute("errorMsg", "Invalid candidate. No constituency mapping found.");
            response.sendRedirect("LoadCandidatesController");
            return;
        }

        // ✅ 5. Check if candidate belongs to user's constituency
        if (candidateConstituency != userConstituency) {
            request.setAttribute("errorMsg", "You can only vote for candidates in your constituency.");
            request.getRequestDispatcher("user_dashboard.jsp").forward(request, response);
            return;
        }

        // 6. Check if user already voted
        UserVoteDAO dao = new UserVoteDAO();
        boolean alreadyVoted = dao.hasAlreadyVoted(userid);
        if (alreadyVoted) {
            request.setAttribute("infoMsg", "You have already voted. You can't vote again.");
            request.getRequestDispatcher("user_dashboard.jsp").forward(request, response);
            return;
        }

        // 7. Save vote into DB with correct csno
        boolean result = dao.castVote(userid, candidateCsno);

        if (result) {
            request.setAttribute("successMsg", "Your vote has been successfully cast.");
        } else {
            request.setAttribute("errorMsg", "Something went wrong. Please try again.");
        }

        // 8. Forward to dashboard
        RequestDispatcher rd = request.getRequestDispatcher("user_dashboard.jsp");
        rd.forward(request, response);
    }
}

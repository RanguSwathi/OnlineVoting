<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.DTO.Candidate, java.util.List" %>
<%
    com.DTO.User user = (com.DTO.User) session.getAttribute("userObj");
    if (user == null) {
        response.sendRedirect("user_login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Cast Your Vote</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" />
    <style>
        body {
            background: linear-gradient(to right, #e0eafc, #cfdef3);
            font-family: 'Segoe UI', sans-serif;
        }
        .card {
            box-shadow: 0 4px 8px rgba(0,0,0,0.1);
        }
        .vote-btn {
            width: 100%;
        }
        .radio-label {
            cursor: pointer;
            transition: all 0.3s ease;
        }
        .radio-label:hover {
            background-color: #f1f1f1;
        }
    </style>
</head>
<body>
<div class="container mt-5">
    <div class="card p-4">
        <h2 class="text-center mb-4 text-primary">Cast Your Vote</h2>
        <form action="CastVoteController" method="post">
            <div class="form-group">
                <%
                    List<Candidate> candidates = (List<Candidate>) request.getAttribute("candidates");
                    if (candidates != null && !candidates.isEmpty()) {
                        for (Candidate c : candidates) {
                %>
                    <div class="form-check mb-2">
                        <input class="form-check-input" type="radio" name="candidateId" id="candidate_<%= c.getCandidateid() %>" value="<%= c.getCandidateid() %>" required>
                        <label class="form-check-label radio-label" for="candidate_<%= c.getCandidateid() %>">
                            <strong><%= c.getCname() %></strong> - <em><%= c.getParty() %></em>
                        </label>
                    </div>
                <%
                        }
                    } else {
                %>
                    <p class="text-danger">No candidates available.</p>
                <%
                    }
                %>
            </div>
            <button type="submit" class="btn btn-success vote-btn">Submit Vote</button>
        </form>
        <a href="user_dashboard.jsp" class="btn btn-secondary">Back</a>
    </div>
</div>
</body>
</html>

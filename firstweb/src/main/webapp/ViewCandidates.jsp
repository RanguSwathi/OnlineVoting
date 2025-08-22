<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.DTO.Candidate" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Candidates</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h3 class="text-center mb-4">All Candidates</h3>

        <%
            List<Candidate> list = (List<Candidate>) request.getAttribute("candidateList");
            if (list == null) {
                out.println("<p style='color:red;'>candidateList attribute is null</p>");
            } else {
                out.println("<p style='color:green;'>candidateList size: " + list.size() + "</p>");
            }
        %>

        <table class="table table-bordered table-striped">
            <thead class="thead-dark">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                    <th>Party</th>
                    <th>Email</th>
                    <th>Phone</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (list != null && !list.isEmpty()) {
                        for (Candidate c : list) {
                %>
                <tr>
                    <td><%= c.getCandidateid() %></td>
                    <td><%= c.getCname() %></td>
                    <td><%= c.getParty() %></td>
                    <td><%= c.getEmail() %></td>
                    <td><%= c.getPhonenumber() %></td>
                    
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="6" class="text-center">No candidates found.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>
    </div>

    <div class="text-center mt-4">
        <a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
    </div>
</body>
</html>

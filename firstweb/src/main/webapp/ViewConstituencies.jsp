<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*, com.DTO.Constituency" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Constituency</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <h3 class="text-center mb-4">All Constituencies</h3>
        <table class="table table-bordered table-striped">
            <thead class="thead-dark">
                <tr>
                    <th>ID</th>
                    <th>Name</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<Constituency> list = (List<Constituency>) request.getAttribute("constituencyList");
                    if (list != null && !list.isEmpty()) {
                        for (Constituency c : list) {
                %>
                <tr>
                    <td><%= c.getConstituencyid() %></td>
                    <td><%= c.getConstituencyname() %></td>
                </tr>
                <% 
                        } 
                    } else {
                %>
                <tr>
                    <td colspan="6" class="text-center">No constituencies found.</td>
                </tr>
                <% } %>
            </tbody>
        </table>
    </div>
    
	<div class="text-center mt-4">
    	<a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
	</div>
    
</body>
</html>

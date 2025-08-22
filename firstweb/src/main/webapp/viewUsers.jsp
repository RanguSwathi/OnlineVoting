<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, com.DTO.User" %>
<%@ page session="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>View All Users</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">

    <div class="container mt-5">
        <h2 class="mb-4 text-primary">Registered Voters</h2>

        <table class="table table-bordered table-striped table-hover shadow-sm bg-white">
            <thead class="thead-dark">
                <tr>
                    <th>ID</th>
                    <th>Voter ID</th>
                    <th>Full Name</th>
                    <th>Username</th>
                    <th>Email</th>
                    <th>Age</th>
                    <th>Phone Number</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    List<User> userList = (List<User>) request.getAttribute("userList");
                    if (userList != null && !userList.isEmpty()) {
                        for (User user : userList) {
                %>
                <tr>
                    <td><%= user.getUserid() %></td>
                    <td><%= user.getVoterid() %></td>
                    <td><%= user.getFullname() %></td>
                    <td><%= user.getUsername() %></td>
                    <td><%= user.getEmail() %></td>
                    <td><%= user.getAge() %></td>
                    <td><%= user.getPhonenumber() %></td>
                    <td>
                        <a href="updateUser.jsp?userid=<%= user.getUserid() %>" class="btn btn-sm btn-warning">Update</a>
                        <a href="deleteUser.jsp?userid=<%= user.getUserid() %>" class="btn btn-sm btn-danger ml-1">Delete</a>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="8" class="text-center">No users found.</td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <a href="admin_dashboard.jsp" class="btn btn-secondary mt-3">Back to Dashboard</a>
    </div>

</body>
</html>

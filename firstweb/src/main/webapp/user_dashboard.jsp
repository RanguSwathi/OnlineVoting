<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.DTO.User" %>
<%
    User user = (User) session.getAttribute("userObj");
    if (user == null) {
        response.sendRedirect("user_login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>User Dashboard</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" />
    <style>
        /* Full-page background */
        body {
            background: url('images/voting-bg.jpg') no-repeat center center fixed;
            background-size: cover;
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
        }

        /* Dark overlay */
        body::before {
            content: "";
            position: fixed;
            top: 0; left: 0; right: 0; bottom: 0;
            background: rgba(0, 0, 0, 0.6);
            z-index: -1;
        }

        .navbar {
            box-shadow: 0px 4px 8px rgba(0,0,0,0.4);
        }

        .card {
            border-radius: 15px;
            box-shadow: 0px 6px 15px rgba(0,0,0,0.3);
            transition: transform 0.3s ease, box-shadow 0.3s ease;
        }

        .card:hover {
            transform: translateY(-5px);
            box-shadow: 0px 10px 20px rgba(0,0,0,0.4);
        }

        .card-header {
            font-size: 1.2rem;
            font-weight: 600;
        }

        .btn {
            border-radius: 25px;
            font-weight: 500;
            transition: 0.3s;
        }

        .btn:hover {
            transform: scale(1.05);
        }

        .welcome-text {
            font-weight: 500;
            font-size: 1.1rem;
        }
    </style>
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <a class="navbar-brand text-light font-weight-bold" href="#">🗳 Online Voting System</a>
    <div class="ml-auto d-flex align-items-center">
        <span class="navbar-text text-light mr-3 welcome-text">Welcome, <%= user.getUsername() %>!</span>
        <form action="LogoutController" method="post" class="mb-0">
            <button type="submit" class="btn btn-outline-light px-3">Logout</button>
        </form>
    </div>
</nav>

<div class="container mt-5">
    <div class="row justify-content-center">
        <!-- Cast Vote Card -->
        <div class="col-md-5 mb-4">
            <div class="card bg-light">
                <div class="card-header bg-info text-white text-center">Cast Your Vote</div>
                <div class="card-body text-center">
                    <p class="mb-3">Select a candidate and submit your vote.</p>
                    <a href="LoadCandidatesController" class="btn btn-primary btn-block">Go to Voting</a>
                </div>
            </div>
        </div>

        <!-- View Results Card -->
        <div class="col-md-5 mb-4">
            <div class="card bg-light">
                <div class="card-header bg-success text-white text-center">View Results</div>
                <div class="card-body text-center">
                    <p class="mb-3">See the election results if available.</p>
                    <a href="ViewResultController" class="btn btn-success btn-block">View Results</a>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>

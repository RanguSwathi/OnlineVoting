<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); 
    response.setHeader("Pragma", "no-cache"); 
    response.setDateHeader("Expires", 0); 

    if (session.getAttribute("adminObj") == null) {
        response.sendRedirect("admin_login.jsp");
        return;
    }
    com.DTO.Admin admin = (com.DTO.Admin) session.getAttribute("adminObj");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin Dashboard - Online Voting System</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body {
            background: url("images/admin_background.png") no-repeat center center fixed;
            background-size: cover;
            font-family: 'Segoe UI', sans-serif;
        }

        .navbar {
            background-color: #212529;
        }

        .navbar-brand {
            font-weight: bold;
            font-size: 1.4rem;
        }

        .main-content {
            display: flex;
            justify-content: center;
            align-items: center;
            padding: 50px 20px;
        }

        .card {
            min-width: 250px;
            max-width: 300px;
            margin: 15px;
            text-align: center;
            color: white;
            box-shadow: 0 4px 10px rgba(0,0,0,0.3);
        }

        .card img {
            height: 200px;
            object-fit: cover;
            border-radius: 5px;
        }

        .card-header {
            font-weight: bold;
        }

        footer {
            background-color: #212529;
            color: white;
            text-align: center;
            padding: 12px 0;
        }
    </style>
</head>
<body>

<nav class="navbar navbar-expand-lg navbar-dark px-4">
    <a class="navbar-brand" href="#">Online Voting System</a>
    <div class="ml-auto d-flex">
        <span class="navbar-text text-light mr-3">Welcome, <%= admin.getAdminname() %>!</span>
        <form action="LogoutController" method="post">
            <button type="submit" class="btn btn-outline-light">Logout</button>
        </form>
    </div>
</nav>

<div class="main-content">
    <div class="row justify-content-center">

        <!-- Manage Candidates -->
        <div class="card bg-primary">
            <div class="card-header">Manage Candidates</div>
            <img src="images/default_candidate.png" alt="Candidates">
            <div class="card-body">
                <a href="AddCandidateController" class="btn btn-light btn-block mb-2">Add</a>
                <a href="UpdateCandidate.jsp" class="btn btn-light btn-block mb-2">Update</a>
                <a href="DeleteCandidate.jsp" class="btn btn-light btn-block mb-2">Delete</a>
                <a href="ViewCandidatesController" class="btn btn-light btn-block">View</a>
            </div>
        </div>

        <!-- Manage Constituencies -->
        <div class="card bg-success">
            <div class="card-header">Manage Constituencies</div>
            <img src="images/default_constituency.png" alt="Constituencies">
            <div class="card-body">
                <a href="AddConstituency.jsp" class="btn btn-light btn-block mb-2">Add</a>
                <a href="UpdateConstituency.jsp" class="btn btn-light btn-block mb-2">Update</a>
                <a href="DeleteConstituency.jsp" class="btn btn-light btn-block mb-2">Delete</a>
                <a href="ViewConstituenciesController" class="btn btn-light btn-block">View</a>
            </div>
        </div>

        <!-- View Results -->
        <div class="card bg-warning">
            <div class="card-header">View Results</div>
            <img src="images/default_viewresults.png" alt="Results">
            <div class="card-body">
                <form action="ViewResultController" method="post">
                    <button type="submit" class="btn btn-light btn-block">View Results</button>
                </form>
            </div>
        </div>

    </div>
</div>

<footer>
    &copy; 2025 Online Voting System. All rights reserved.
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

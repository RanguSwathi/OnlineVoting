<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); 
    response.setHeader("Pragma", "no-cache"); 
    response.setDateHeader("Expires", 0); 
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Online Voting System</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <!-- Bootstrap CSS CDN -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
    
    <!-- Custom Styles -->
    <style>
        body {
            background: linear-gradient(to right, #f8f9fa, #e9ecef);
            margin: 0;
            padding: 0;
            font-family: 'Segoe UI', sans-serif;
        }
        .header {
            background: linear-gradient(90deg, #212529, #495057);
            padding: 15px 30px;
            color: white;
            box-shadow: 0 2px 6px rgba(0,0,0,0.3);
        }
        .logo-name {
            font-size: 1.6rem;
            font-weight: bold;
            display: flex;
            align-items: center;
        }
        .logo-name img {
            border-radius: 50%;
            border: 2px solid white;
        }
        .main-image {
            width: 100%;
            max-width: 950px;
            height: auto;
            margin: 40px auto;
            display: block;
            border-radius: 12px;
            box-shadow: 0 4px 15px rgba(0,0,0,0.3);
        }
        .footer {
            background: linear-gradient(90deg, #212529, #495057);
            color: white;
            text-align: center;
            padding: 12px 0;
            font-size: 14px;
            position: relative;
            margin-top: 30px;
        }
        .btn-outline-light:hover {
            background-color: white;
            color: #212529 !important;
            transition: 0.3s;
        }
        .dropdown-menu a:hover {
            background-color: #f1f1f1;
        }
    </style>
</head>
<body>

    <!-- Header Section -->
    <div class="header d-flex justify-content-between align-items-center">
        <div class="logo-name">
            <img src="images/voting.jpeg" alt="Logo" width="45" height="45" class="mr-2">
            Online Voting System
        </div>
        <div class="d-flex align-items-center">
            <!-- User Dropdown -->
            <div class="dropdown mr-2">
                <button class="btn btn-outline-light dropdown-toggle" type="button" id="userDropdown" data-toggle="dropdown" aria-haspopup="true" aria-expanded="false">
                    User
                </button>
                <div class="dropdown-menu dropdown-menu-right" aria-labelledby="userDropdown">
                    <a class="dropdown-item" href="user_registration.jsp">User Registration</a>
                    <a class="dropdown-item" href="user_login.jsp">User Login</a>
                </div>
            </div>
            <!-- Admin Login Button -->
            <a href="admin_login.jsp" class="btn btn-outline-light">Admin Login</a>
        </div>
    </div>

    <!-- Main Image Section -->
    <div class="container-fluid p-0 text-center">
        <img src="images/voting1.jpg" alt="Voting Image" class="main-image">
        <h2 class="mt-4 text-dark">Welcome to the Online Voting System</h2>
        <p class="lead text-secondary">Secure • Transparent • Easy Voting Experience</p>
    </div>

    <!-- Footer Section -->
    <div class="footer">
        &copy; 2025 Online Voting System. All rights reserved.
    </div>

    <!-- Bootstrap JS and dependencies -->
    <script src="https://code.jquery.com/jquery-3.5.1.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.DTO.Constituency" %>
<%
    response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate"); 
    response.setHeader("Pragma", "no-cache"); 
    response.setDateHeader("Expires", 0); 

    List<Constituency> constituencyList = (List<Constituency>) request.getAttribute("constituencyList");
    if (constituencyList == null) {
        // Load from DAO directly if servlet didn't set it
        com.DAO.ConstituencyDAO dao = new com.DAO.ConstituencyDAO();
        constituencyList = dao.getAllConstituencies();
    }
%>

%> 
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>User Registration</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css">
    <style>
        body {
            background: linear-gradient(to right, #3f87a6, #ebf8e1);
        }
        .register-form {
            background: white;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
        }
        .form-title {
            font-weight: bold;
            color: #0d6efd;
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <div class="row justify-content-center">
            <div class="col-md-8 register-form">
                <h3 class="form-title text-center mb-4">User Registration</h3>
                <form action="UserRegisterController" method="post">
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Voter ID</label>
                            <input type="text" name="voterid" class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label>Full Name</label>
                            <input type="text" name="fullname" class="form-control" required>
                        </div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Username</label>
                            <input type="text" name="username" class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label>Password</label>
                            <input type="password" name="password" class="form-control" required>
                        </div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Age</label>
                            <input type="number" name="age" class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label>Email</label>
                            <input type="email" name="email" class="form-control" required>
                        </div>
                    </div>
                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Phone Number</label>
                            <input type="text" name="phonenumber" class="form-control" required>
                        </div>
                        <div class="col-md-6">
                            <label>Constituency</label>
                            <select name="constituencyid" class="form-control" required>
                                <option value="">-- Select Constituency --</option>
                                <%
                                    if (constituencyList != null) {
                                        for (Constituency c : constituencyList) {
                                %>
                                            <option value="<%=c.getConstituencyid()%>"><%=c.getConstituencyname()%></option>
                                <%
                                        }
                                    }
                                %>
                            </select>
                        </div>
                    </div>
                    <div class="row mb-4">
                        <div class="col-md-12 d-flex align-items-end">
                            <button type="submit" class="btn btn-primary w-100">Register</button>
                        </div>
                    </div>
                    <div class="text-center">
                        <p>Already have an account? <a href="user_login.jsp">Login here</a></p>
                    </div>
                </form>
            </div>
        </div>
    </div>
</body>
</html>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.DTO.Constituency" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Candidate</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <!-- Bootstrap CSS -->
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h4 class="mb-0">Add Candidate</h4>
            </div>
            <div class="card-body">
                <!-- This servlet handles saving -->
                <form action="AddCandidateController" method="post">
                    <div class="form-group">
                        <label for="cname">Candidate Name</label>
                        <input type="text" name="cname" id="cname" class="form-control" placeholder="Enter Candidate Name" required>
                    </div>
                    <div class="form-group">
                        <label for="password">Password</label>
                        <input type="password" name="password" id="password" class="form-control" placeholder="Enter Password" required>
                    </div>
                    <div class="form-group">
                        <label for="party">Party</label>
                        <input type="text" name="party" id="party" class="form-control" placeholder="Enter Party" required>
                    </div>
                    <div class="form-group">
                        <label for="email">Email</label>
                        <input type="email" name="email" id="email" class="form-control" placeholder="Enter Email" required>
                    </div>
                    <div class="form-group">
                        <label for="phonenumber">Phone Number</label>
                        <input type="text" name="phonenumber" id="phonenumber" class="form-control" placeholder="Enter Phone Number" required>
                    </div>

                    <!-- Constituency Dropdown -->
                    <div class="form-group">
                        <label for="constituencyid">Select Constituency</label>
                        <select name="constituencyid" id="constituencyid" class="form-control" required>
                            <option value="">-- Select Constituency --</option>
                            <%
                                List<Constituency> constituencyList = (List<Constituency>) request.getAttribute("constituencyList");
                                if (constituencyList != null && !constituencyList.isEmpty()) {
                                    for (Constituency c : constituencyList) {
                            %>
                                        <option value="<%= c.getConstituencyid() %>"><%= c.getConstituencyname() %></option>
                            <%
                                    }
                                } else {
                            %>
                                <option value="">No constituencies available</option>
                            <%
                                }
                            %>
                        </select>
                    </div>

                    <div class="text-center">
                        <button type="submit" class="btn btn-success btn-block">Add Candidate</button>
                    </div>
                </form>
            </div>
        </div>
    </div>

    <div class="text-center mt-4">
        <!-- Back to dashboard -->
        <a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

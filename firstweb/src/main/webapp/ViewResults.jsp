<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@page import="java.util.*" %>
<%@page import="com.DTO.Candidate" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>View Results</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
    <style>
        body {
            background: linear-gradient(to right, #e0eafc, #cfdef3);
            font-family: 'Segoe UI', sans-serif;
        }
        .container {
            max-width: 800px;
            margin: auto;
        }
        .result-card {
            background: white;
            padding: 20px;
            border-radius: 15px;
            box-shadow: 0 0 10px rgba(0,0,0,0.2);
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="container mt-5">
        <h2 class="text-center mb-4">Election Results</h2>
        <%
        List<Map<String, String>> results = (List<Map<String, String>>) request.getAttribute("results");
        if (results != null && !results.isEmpty()) {
            for (Map<String, String> result : results) {
        %>
            <div class="result-card">
                <h4><strong>Name:</strong> <%= result.get("cname") %></h4>
                <p><strong>Party:</strong> <%= result.get("party") %></p>
                <p><strong>Votes:</strong> <%= result.get("votes") %></p>
            </div>
        <%
                }
            } else {
        %>
            <div class="alert alert-warning text-center">
                No results found.
            </div>
        <%
            }
        %>
    </div>
    
</body>
</html>

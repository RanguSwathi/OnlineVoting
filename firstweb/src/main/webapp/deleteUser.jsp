<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Delete User</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <div class="alert alert-danger p-4 shadow-sm rounded">
            <h4 class="mb-4">Delete Confirmation</h4>
            <p>Are you sure you want to delete user <strong>${user.username}</strong>?</p>
            <form action="DeleteUserController" method="post">
                <input type="hidden" name="userid" id="userid" >
                <button type="submit" class="btn btn-danger">Yes, Delete</button>
                <a href="admin_dashboard.jsp" class="btn btn-secondary ml-2">Cancel / Back</a>
            </form>
        </div>
    </div>
</body>
</html>

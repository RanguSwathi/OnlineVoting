<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Update User</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body class="bg-light">
    <div class="container mt-5">
        <h2 class="text-primary mb-4">Update User Details</h2>
        <form action="UpdateUserController" method="post" class="border p-4 bg-white shadow-sm rounded">
            <input type="hidden" name="userid" value="${user.userid}" />

            <div class="form-group">
                <label>Full Name</label>
                <input type="text" name="fullname" id="fullname" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Username</label>
                <input type="text" name="username" id="username" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Password</label>
                <input type="password" name="password" id="password" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Email</label>
                <input type="email" name="email" id="email" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Age</label>
                <input type="number" name="age" id="age" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Voter ID</label>
                <input type="text" name="voterid" id="voterid" class="form-control" required />
            </div>

            <div class="form-group">
                <label>Phone Number</label>
                <input type="text" name="phonenumber" id="phonenumber" class="form-control" required />
            </div>

            <button type="submit" class="btn btn-success">Update</button>
            <a href="admin_dashboard.jsp" class="btn btn-secondary ml-2">Back to Dashboard</a>
        </form>
    </div>
</body>
</html>

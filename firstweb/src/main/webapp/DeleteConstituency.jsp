<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Delete Constituency</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
</head>
<body>
    <div class="container mt-5">
        <div class="card shadow">
            <div class="card-header bg-danger text-white">
                <h4>Delete Constituency</h4>
            </div>
            <div class="card-body">
                <form action="DeleteConstituencyController" method="post">
                    <div class="form-group">
                        <label for="id">Constituency ID</label>
                        <input type="text" name="constituencyid" id="constituencyid" class="form-control" placeholder="Enter Constituency ID to Delete" required>
                    </div>
                    <button type="submit" class="btn btn-danger btn-block">Delete</button>
                </form>
            </div>
        </div>
    </div>
    <div class="text-center mt-4">
    	<a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
	</div>
</body>
</html>

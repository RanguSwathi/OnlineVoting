<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.DTO.Candidate" %>
<!DOCTYPE html>
	<html>
	<head>
		<meta charset="UTF-8">
		<title>Update Constituency</title>
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
	</head>
	<body>
		<div class="container mt-5">
			<div class="card">
				<div class="card-header bg-info text-white">
					<h4>Update Constituency</h4>
				</div>
				<div class="card-body">
					<form action="UpdateConstituencyController" method="post">
						<div class="form-group">
							<label for="constituencyid">Constituency ID</label>
							<input type="text" name="constituencyid" id="constituencyid" class="form-control" placeholder="Enter ID to Update">
						</div>
						<div class="form-group">
							<label for="constituencyname">Constituency Name</label>
							<input type="text" name="constituencyname" id="constituencyname" class="form-control">
						</div>
						
                    	<button type="submit" class="btn btn-primary btn-block">Update Constituency</button>
					</form>
				</div>
			</div>
		</div>
		<div class="text-center mt-4">
    		<a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
		</div>
	</body>
</html>
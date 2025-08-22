<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="com.DTO.Candidate" %>
<!DOCTYPE html>
	<html>
	<head>
		<meta charset="UTF-8">
		<title>Update Candidate</title>
		<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css">
	</head>
	<body>
		<div class="container mt-5">
			<div class="card">
				<div class="card-header bg-info text-white">
					<h4>Update Candidate</h4>
				</div>
				<div class="card-body">
					<form action="UpdateCandidateController" method="post">
						<div class="form-group">
							<label for="candidateid">Candidate ID</label>
							<input type="text" name="candidateid" id="candidateid" class="form-control" placeholder="EnternID to Update">
						</div>
						<div class="form-group">
							<label for="cname">Candidate Name</label>
							<input type="text" name="cname" id="cname" class="form-control">
						</div>
						<div class="form-group">
    						<label for="password">Password</label>
    						<input type="text" name="password" id="password" class="form-control" required>
						</div>
						<div class="form-group">
    						<label for="party">Party</label>
    						<input type="text" name="party" id="party" class="form-control" required>
						</div>
						<div class="form-group">
                        	<label for="email">Email</label>
                        	<input type="email" name="email" id="email" class="form-control" required>
                    	</div>
                    	<div class="form-group">
                        	<label for="phonenumber">Phone Number</label>
                        	<input type="text" name="phonenumber" id="phonenumber" class="form-control" required>
                    	</div>
                    	<button type="submit" class="btn btn-primary btn-block">Update Candidate</button>
					</form>
				</div>
			</div>
		</div>
		<div class="text-center mt-4">
    		<a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
		</div>
	</body>
</html>
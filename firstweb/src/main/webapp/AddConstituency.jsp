<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8" />
    <title>Add Constituency</title>
    <meta name="viewport" content="width=device-width, initial-scale=1" />
    
    <!-- Bootstrap CSS -->
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/css/bootstrap.min.css"
      rel="stylesheet"
    />
</head>
<body>
    <div class="container mt-5">
        <div class="card shadow">
            <div class="card-header bg-primary text-white">
                <h4 class="mb-0">Add Constituency</h4>
            </div>
            <div class="card-body">
                <form action="AddConstituencyController" method="post" novalidate>
                    <div class="form-group">
                        <label for="constituencyname">Constituency Name</label>
                        <input
                          type="text"
                          name="constituencyname"
                          id="constituencyname"
                          class="form-control"
                          placeholder="Enter Constituency Name"
                          required
                          autofocus
                        />
                    </div>
                    <div class="text-center">
                        <button type="submit" class="btn btn-success btn-block">
                          Add Constituency
                        </button>
                    </div>
                </form>
            </div>
        </div>

        <div class="text-center mt-4">
            <a href="admin_dashboard.jsp" class="btn btn-secondary">Back</a>
        </div>
    </div>

    <!-- Bootstrap JS & dependencies -->
    <script src="https://cdn.jsdelivr.net/npm/jquery@3.5.1/dist/jquery.slim.min.js"></script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@4.6.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>

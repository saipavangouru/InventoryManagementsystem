<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>

<body class="bg-light">

<div class="container mt-5">

    <div class="card p-4 mx-auto shadow" style="max-width: 400px;">
        
        <h3 class="text-center mb-3">Register</h3>

        <form action="register" method="post">

            <div class="mb-3">
                <label class="form-label">Username</label>
                <input type="text" name="username" class="form-control" placeholder="Enter username" required/>
            </div>

            <div class="mb-3">
                <label class="form-label">Password</label>
                <input type="password" name="password" class="form-control" placeholder="Enter password" required/>
            </div>

            <button class="btn btn-success w-100">Register</button>

        </form>

        <div class="text-center mt-3">
            <a href="login">Already have an account? Login</a>
        </div>

    </div>

</div>

</body>
</html>

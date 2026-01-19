<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Job Seeker Login</title>
<style>
    body {
        font-family: 'Poppins', sans-serif;
        background: linear-gradient(135deg, #74ABE2, #5563DE);
        display: flex;
        justify-content: center;
        align-items: center;
        height: 100vh;
        margin: 0;
    }

    form {
        background-color: #fff;
        color: #333;
        padding: 40px;
        border-radius: 15px;
        box-shadow: 0 5px 20px rgba(0,0,0,0.3);
        width: 380px;
        text-align: center;
    }

    h2 {
        color: #444;
        margin-bottom: 8px;
    }

    p.subtitle {
        color: #666;
        font-size: 14px;
        margin-bottom: 20px;
    }

    input[type="email"],
    input[type="password"] {
        width: 100%;
        padding: 10px;
        margin: 10px 0;
        border: 1px solid #ccc;
        border-radius: 6px;
        font-size: 14px;
        outline: none;
        transition: 0.2s;
    }

    input:focus {
        border-color: #5563DE;
        box-shadow: 0 0 5px rgba(85,99,222,0.4);
    }

    input[type="submit"] {
        background-color: #5563DE;
        color: #fff;
        border: none;
        padding: 12px 25px;
        border-radius: 8px;
        cursor: pointer;
        font-size: 16px;
        margin-top: 10px;
        transition: all 0.3s ease;
        font-weight: 600;
        width: 100%;
    }

    input[type="submit"]:hover {
        background-color: #333;
        transform: scale(1.05);
    }

    .signup-link {
        margin-top: 15px;
        font-size: 14px;
        color: #333;
    }

    .signup-link a {
        color: #5563DE;
        text-decoration: none;
        font-weight: 600;
    }

    .signup-link a:hover {
        text-decoration: underline;
    }
</style>
</head>
<body>

<form action="jssignin">
    <h2>Job Seeker Login</h2>
    <p class="subtitle">Access your account to explore the latest job opportunities</p>

    <input type="email" name="email" placeholder="Enter email" required="required"><br>
    <input type="password" name="password" placeholder="Enter password" required="required"><br>

    <input type="submit" value="Login">

    <div class="signup-link">
        Don't have an account? <a href="jobseekerSignup.html">Sign Up</a>
    </div>
</form>

</body>
</html>

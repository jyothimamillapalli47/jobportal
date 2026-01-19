<%@page import="model.JobsPostedPojo"%>
<%@page import="java.util.List"%>
<%@page import="model.JobsPostedDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Job Posted Successfully</title>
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
    .container {
        background-color: white;
        padding: 40px 50px;
        border-radius: 15px;
        box-shadow: 0 5px 20px rgba(0, 0, 0, 0.3);
        text-align: center;
        width: 90%;
        max-width: 500px;
    }
    h2 {
        color: #333;
        margin-bottom: 20px;
        font-size: 24px;
    }
    p {
        color: #555;
        font-size: 18px;
        margin-bottom: 30px;
    }
    .btn {
        background-color: #5563DE;
        color: white;
        border: none;
        padding: 12px 20px;
        margin: 8px;
        border-radius: 8px;
        cursor: pointer;
        font-weight: 600;
        transition: 0.3s;
    }
    .btn:hover {
        background-color: #333;
        transform: scale(1.05);
    }
</style>
</head>
<body>

<div class="container">
    <h2>✅ Job Posted Successfully!</h2>
    <p>Your job post has been uploaded successfully.</p>
    
    <a href="jrhomepage.html"><button class="btn">🏠 Back to Home</button></a>
    <a href="viewappliedjobs"><button class="btn">📋 View Applications</button></a>
    <a href="jrlogout"><button class="btn">🚪 Logout</button></a>
</div>

</body>
</html>

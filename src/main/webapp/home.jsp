<%@page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html lang="en">
    <style>
        div{
            text-align: center;
            margin-top: 50px;
            font-size: large;
        }
    </style>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Home</title>
</head>
<body>
    <div>
        <h1>Welcome to HealthHub@UTM</h1>
        <p>Your gateway to managing health and wellness.</p>
        <a href="${pageContext.request.contextPath}/form.html">Go to BMI Form</a><br>
        <a href="${pageContext.request.contextPath}/profile">Go to Profile Page</a>
        <a href="${pageContext.request.contextPath}/admin/person/list">Go to Admin View Page</a>
    </div>
    
</body>
</html>
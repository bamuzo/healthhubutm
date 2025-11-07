<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Profile</title>
</head>
<body>
    <h1>User Profile</h1>
    <p>Welcome, ${sessionScope.username}!</p>
    <p>Username: ${sessionScope.username}</p>
    <p>Role: ${sessionScope.role}</p>
    <button onclick="location.href='${pageContext.request.contextPath}/logout'">Logout</button>
    <button onclick="location.href='${pageContext.request.contextPath}/form.html'">Go to BMI Form</button>
</body>
</html>
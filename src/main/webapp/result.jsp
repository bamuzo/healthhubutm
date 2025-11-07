<%@ page import="com.example.healthhub.model.Person" %>
<%@ page isELIgnored="false" %>

<%
    Person person = (Person) request.getAttribute("person");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>BMI Result</title>
</head>
<body style="font-family:Arial; text-align:center;">
    <h2>HealthHub@UTM - Result</h2>
    <p><strong>Name:</strong> ${person.getName()}</p>
    <p><strong>Gender:</strong> ${person.getGender()}</p>
    <p><strong>Year of Birth:</strong> ${person.getYearOfBirth()}</p>
    <p><strong>Height:</strong> ${person.getHeight()} m</p>
    <p><strong>Weight:</strong> ${person.getWeight()} kg</p>
    <hr>
    <h3>Your BMI: ${String.format("%.2f", person.getBmi())}</h3>
    <p><strong>Category:</strong> ${person.getBmiCategory()}</p>

    <a href="form.html">Calculate Again</a> 
    <a href="${pageContext.request.getContextPath()}/index.jsp">Home</a>
</body>
</html>

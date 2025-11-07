<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page isELIgnored="false" %>
<!DOCTYPE html>

<html>
    <head>
        <title> List of all people's BMI</title>
    </head>
    <body>
        <div class="container">
            <h1>Admin View: People's BMI</h1>

            <c:choose>
                <c:when test="${not empty persons}">
                    <table border="1" style="width:100%; border-collapse: collapse;">
                        <thead>
                            <tr>
                                <th>Name</th>
                                <th>Age</th>
                                <th>Height</th>
                                <th>Weight</th>
                                <th>BMI</th>
                                <th>Category</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="person" items="${persons}" varStatus="loop">
                                <tr>
                                    <td>${person.name}</td>
                                    <td>${person.yearOfBirth}</td>
                                    <td>${person.height}</td>
                                    <td>${person.weight}</td>
                                    <td>${person.bmi}</td>
                                    <td>${person.bmiCategory}</td>
                                    <td>
        <td>
            <form action="${pageContext.request.contextPath}/admin/person/delete" method="post">
                <input type="hidden" name="index" value="${loop.index}">
                <button type="submit">Delete</button>
            </form>
        </td>
</form>
</td>

                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <p>No person data found in the repository.</p>
                </c:otherwise> 
            </c:choose>
        </div>
        <a href="${pageContext.request.contextPath}/home.jsp">Return to Home page </a>

    </body>
    
</html>
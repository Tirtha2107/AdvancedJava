<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><title>Welcome</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Welcome Page</h1>
<c:choose>
    <c:when test="${not empty param.studentName}">
        <div class="result">
            <h2>Welcome, <c:out value="${param.studentName}" />!</h2>
            <p>You have successfully logged in.</p>
        </div>
    </c:when>
    <c:otherwise>
        <p class="error">Please enter your name through the login form.</p>
        <a href="login.jsp">Go to Login</a>
    </c:otherwise>
</c:choose>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Welcome</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

    <h1>Login Result</h1>

    <%
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        if ("student".equals(username) && "1234".equals(password)) {
    %>

        <div class="result">
            <h2>Welcome, <%= username %>!</h2>
            <p>Login successful.</p>
        </div>

    <%
        } else {
    %>

        <div class="error">
            <h2>Invalid Username or Password!</h2>
            <p>Please enter correct login details.</p>
        </div>

        <a href="login.jsp">Try Again</a>

    <%
        }
    %>

    <br>
    <a class="back" href="index.jsp">Back to Home</a>

</div>
</body>
</html>

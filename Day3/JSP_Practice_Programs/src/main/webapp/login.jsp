<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html><head><title>Login</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Student Login</h1>
<form action="welcome.jsp" method="post">
    <label>Enter your name:</label>
    <input type="text" name="studentName" required>
    <button type="submit">Login</button>
</form>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

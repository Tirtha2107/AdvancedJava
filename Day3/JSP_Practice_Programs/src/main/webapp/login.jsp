
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Student Login</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
<div class="container">

    <h1>Student Login</h1>

    <form action="welcome.jsp" method="post">

        <label>Enter Username:</label>
        <input type="text" name="username" required>

        <label>Enter Password:</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>

    </form>

    <a class="back" href="index.jsp">Back to Home</a>

</div>
</body>
</html>

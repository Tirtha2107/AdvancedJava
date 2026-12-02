<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html><head><title>Square and Cube</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Square and Cube Calculator</h1>
<form method="post" action="squarecube.jsp">
    <label>Enter a number:</label>
    <input type="number" name="number" step="any" required>
    <button type="submit">Calculate</button>
</form>
<%
    String input = request.getParameter("number");
    if (input != null && !input.trim().isEmpty()) {
        try {
            double number = Double.parseDouble(input);
%>
<div class="result">
    <p>Number: <%= number %></p>
    <p>Square: <%= number * number %></p>
    <p>Cube: <%= number * number * number %></p>
</div>
<%
        } catch (NumberFormatException e) {
%>
<p class="error">Please enter a valid number.</p>
<%
        }
    }
%>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

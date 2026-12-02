<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html><head><title>Session Scope</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Maintain Student Name in Session</h1>
<form method="post" action="session.jsp">
    <label>Enter student name:</label>
    <input type="text" name="studentName" required>
    <button type="submit">Save in Session</button>
</form>
<%
    String studentName = request.getParameter("studentName");
    if (studentName != null && !studentName.trim().isEmpty()) {
        session.setAttribute("studentName", studentName.trim());
    }
%>
<% if (session.getAttribute("studentName") != null) { %>
<div class="result">
    <p>Student name stored in session: <b><%= session.getAttribute("studentName") %></b></p>
    <p>Session ID: <%= session.getId() %></p>
</div>
<% } %>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

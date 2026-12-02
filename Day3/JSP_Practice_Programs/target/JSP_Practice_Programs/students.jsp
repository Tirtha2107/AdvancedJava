<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><title>Student List</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Student List using JSTL c:forEach</h1>
<c:set var="students" value="${['Asha', 'Rahul', 'Priya', 'Amit', 'Neha']}" />
<table>
    <tr><th>No.</th><th>Student Name</th></tr>
    <c:forEach var="student" items="${students}" varStatus="status">
        <tr><td><c:out value="${status.count}" /></td><td><c:out value="${student}" /></td></tr>
    </c:forEach>
</table>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

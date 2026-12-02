<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html><head><title>Student Result</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>Student Result using JSTL</h1>
<c:set var="marks" value="76" />
<p><b>Student:</b> Asha</p>
<p><b>Marks:</b> <c:out value="${marks}" /> / 100</p>
<c:choose>
    <c:when test="${marks >= 75}">
        <p class="success">Result: Distinction</p>
    </c:when>
    <c:when test="${marks >= 40}">
        <p class="success">Result: Pass</p>
    </c:when>
    <c:otherwise>
        <p class="error">Result: Fail</p>
    </c:otherwise>
</c:choose>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

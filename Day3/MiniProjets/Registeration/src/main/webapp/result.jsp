
<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Registration Details</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/style.css">
</head>

<body>

<div class="container result">

    <h1>Registration Details</h1>

    <p>
        <strong>Student Name:</strong>
        <c:out value="${param.name}" />
    </p>

    <p>
        <strong>Roll Number:</strong>
        <c:out value="${param.roll}" />
    </p>

    <p>
        <strong>Department:</strong>
        <c:out value="${param.department}" />
    </p>

    <a href="index.html">Back to Registration</a>

</div>

</body>
</html>

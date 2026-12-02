<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
    private int visitCount = 0;

    public void jspInit() {
        System.out.println("JSP Life Cycle: jspInit() called – JSP initialized.");
    }

    public void jspDestroy() {
        System.out.println("JSP Life Cycle: jspDestroy() called – JSP destroyed.");
    }
%>
<!DOCTYPE html>
<html><head><title>JSP Life Cycle</title><link rel="stylesheet" href="css/style.css"></head>
<body><div class="container">
<h1>JSP Life Cycle Demonstration</h1>
<%
    visitCount++;
    System.out.println("JSP Life Cycle: _jspService() is processing a request. Visit count = " + visitCount);
%>
<div class="result">
    <p><b>jspInit():</b> Called once when the JSP servlet is initialized.</p>
    <p><b>_jspService():</b> Called for each request. It processes the request and creates the response.</p>
    <p><b>jspDestroy():</b> Called before the JSP servlet is removed from service.</p>
    <p><b>Current page visits:</b> <%= visitCount %></p>
</div>
<p>Refresh this page and check the Tomcat terminal/console for messages.</p>
<a class="back" href="index.jsp">Back to Home</a>
</div></body></html>

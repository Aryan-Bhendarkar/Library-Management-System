<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error - Library System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">&#128218; Library System</div>
    <ul class="nav-links">
        <li><a href="${pageContext.request.contextPath}/">Home</a></li>
    </ul>
</nav>
<div class="container">
    <div class="error-box">
        <h1>&#9888; ${errorTitle}</h1>
        <p>${errorMessage}</p>
        <a href="${pageContext.request.contextPath}/" class="btn btn-primary">Go Home</a>
    </div>
</div>
</body>
</html>

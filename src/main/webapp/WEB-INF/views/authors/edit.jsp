<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c"    uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>${pageTitle} - Library System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<nav class="navbar">
    <div class="nav-brand">&#128218; Library System</div>
    <ul class="nav-links">
        <li><a href="${pageContext.request.contextPath}/">Home</a></li>
        <li><a href="${pageContext.request.contextPath}/authors">Authors</a></li>
        <li><a href="${pageContext.request.contextPath}/books">Books</a></li>
    </ul>
</nav>

<div class="container">
    <div class="page-header">
        <h1>${pageTitle}</h1>
        <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">&#8592; Back</a>
    </div>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>

    <div class="form-card">
        <form:form method="post" modelAttribute="author"
                   action="${pageContext.request.contextPath}/authors/edit/${author.id}">
            <div class="form-group">
                <label for="name">Full Name *</label>
                <form:input path="name" id="name" cssClass="form-control"/>
                <form:errors path="name" cssClass="field-error"/>
            </div>
            <div class="form-group">
                <label for="email">Email Address *</label>
                <form:input path="email" id="email" type="email" cssClass="form-control"/>
                <form:errors path="email" cssClass="field-error"/>
            </div>
            <div class="form-row">
                <div class="form-group">
                    <label for="country">Country</label>
                    <form:input path="country" id="country" cssClass="form-control"/>
                    <form:errors path="country" cssClass="field-error"/>
                </div>
                <div class="form-group">
                    <label for="birthYear">Birth Year</label>
                    <form:input path="birthYear" id="birthYear" type="number"
                                cssClass="form-control"/>
                    <form:errors path="birthYear" cssClass="field-error"/>
                </div>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-warning">&#10003; Update Author</button>
                <a href="${pageContext.request.contextPath}/authors" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>

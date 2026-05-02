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
        <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">&#8592; Back</a>
    </div>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>

    <div class="form-card">
        <form:form method="post" modelAttribute="book"
                   action="${pageContext.request.contextPath}/books/edit/${book.id}">
            <div class="form-group">
                <label for="title">Book Title *</label>
                <form:input path="title" id="title" cssClass="form-control"/>
                <form:errors path="title" cssClass="field-error"/>
            </div>
            <div class="form-row">
                <div class="form-group">
                    <label for="genre">Genre</label>
                    <form:input path="genre" id="genre" cssClass="form-control"/>
                </div>
                <div class="form-group">
                    <label for="publishYear">Publish Year</label>
                    <form:input path="publishYear" id="publishYear" type="number"
                                cssClass="form-control"/>
                    <form:errors path="publishYear" cssClass="field-error"/>
                </div>
            </div>
            <div class="form-row">
                <div class="form-group">
                    <label for="price">Price ($)</label>
                    <form:input path="price" id="price" type="number" step="0.01"
                                cssClass="form-control"/>
                    <form:errors path="price" cssClass="field-error"/>
                </div>
                <div class="form-group">
                    <label for="author.id">Author *</label>
                    <form:select path="author.id" id="author.id" cssClass="form-control">
                        <c:forEach var="a" items="${authors}">
                            <form:option value="${a.id}" label="${a.name}"/>
                        </c:forEach>
                    </form:select>
                </div>
            </div>
            <div class="form-actions">
                <button type="submit" class="btn btn-warning">&#10003; Update Book</button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form:form>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>

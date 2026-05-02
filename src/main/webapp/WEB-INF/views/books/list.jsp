<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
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
        <a href="${pageContext.request.contextPath}/books/add" class="btn btn-primary">&#43; Add Book</a>
    </div>

    <c:if test="${not empty successMsg}">
        <div class="alert alert-success">${successMsg}</div>
    </c:if>
    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>

    <div class="table-container">
        <table class="data-table">
            <thead>
                <tr>
                    <th>#</th>
                    <th>Title</th>
                    <th>Genre</th>
                    <th>Year</th>
                    <th>Price ($)</th>
                    <th>Author</th>
                    <th>Country</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:choose>
                    <c:when test="${empty bookDTOs}">
                        <tr><td colspan="8" class="empty-row">No books found.</td></tr>
                    </c:when>
                    <c:otherwise>
                        <c:forEach var="dto" items="${bookDTOs}" varStatus="st">
                            <tr>
                                <td>${st.count}</td>
                                <td><strong>${dto.title}</strong></td>
                                <td><span class="genre-tag">${dto.genre}</span></td>
                                <td>${dto.publishYear}</td>
                                <td>${dto.price}</td>
                                <td>${dto.authorName}</td>
                                <td>${dto.authorCountry}</td>
                                <td class="action-cell">
                                    <a href="${pageContext.request.contextPath}/books/edit/${dto.bookId}"
                                       class="btn btn-sm btn-warning">&#9998; Edit</a>
                                </td>
                            </tr>
                        </c:forEach>
                    </c:otherwise>
                </c:choose>
            </tbody>
        </table>
    </div>
    <p class="table-note">
        &#8505; Book list is populated via an INNER JOIN between the <strong>books</strong>
        and <strong>authors</strong> tables.
    </p>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System</p>
</footer>
</body>
</html>

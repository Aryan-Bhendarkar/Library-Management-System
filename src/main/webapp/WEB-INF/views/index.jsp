<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Library Management System</title>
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

<div class="hero">
    <h1>Welcome to Library Management</h1>
    <p>Manage your books and authors efficiently</p>
</div>

<div class="container">
    <div class="stats-grid">
        <div class="stat-card">
            <div class="stat-icon">&#9997;</div>
            <div class="stat-number">${totalAuthors}</div>
            <div class="stat-label">Authors</div>
            <a href="${pageContext.request.contextPath}/authors" class="btn btn-primary">View Authors</a>
        </div>
        <div class="stat-card">
            <div class="stat-icon">&#128218;</div>
            <div class="stat-number">${totalBooks}</div>
            <div class="stat-label">Books</div>
            <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">View Books</a>
        </div>
    </div>

    <div class="quick-actions">
        <h2>Quick Actions</h2>
        <div class="action-grid">
            <a href="${pageContext.request.contextPath}/authors/add" class="action-card">
                <span class="action-icon">&#43;</span>
                <span>Add Author</span>
            </a>
            <a href="${pageContext.request.contextPath}/books/add" class="action-card">
                <span class="action-icon">&#43;</span>
                <span>Add Book</span>
            </a>
            <a href="${pageContext.request.contextPath}/authors" class="action-card">
                <span class="action-icon">&#128209;</span>
                <span>Browse Authors</span>
            </a>
            <a href="${pageContext.request.contextPath}/books" class="action-card">
                <span class="action-icon">&#128209;</span>
                <span>Browse Books</span>
            </a>
        </div>
    </div>
</div>

<footer class="footer">
    <p>&copy; 2024 Library Management System &mdash; Spring Boot Project</p>
</footer>
</body>
</html>

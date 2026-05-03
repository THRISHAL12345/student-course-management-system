<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${pageTitle}</title>
    <link rel="stylesheet" href="<c:url value='/css/style.css'/>">
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>🎓 Student Course Management System</h1>
            <p>Manage Students, Courses, and Enrollments</p>
        </div>

        <div class="home-grid">
            <div class="home-card">
                <h2>👨‍🎓 Students</h2>
                <p>Manage student information, view enrolled courses, and track academic progress</p>
                <a href="<c:url value='/students'/>" class="btn">View Students</a>
            </div>

            <div class="home-card">
                <h2>📚 Courses</h2>
                <p>Manage courses, view enrolled students, and update course information</p>
                <a href="<c:url value='/courses'/>" class="btn">View Courses</a>
            </div>

            <div class="home-card">
                <h2>🔗 Enrollments</h2>
                <p>View student-course relationships and enrollment details</p>
                <a href="<c:url value='/students/with-courses'/>" class="btn">View Enrollments</a>
            </div>
        </div>

        <div class="card" style="margin-top: 30px;">
            <div class="card-header">Quick Actions</div>
            <div class="nav-menu">
                <a href="<c:url value='/students/new'/>" class="btn btn-success">+ Add New Student</a>
                <a href="<c:url value='/courses/new'/>" class="btn btn-success">+ Add New Course</a>
                <a href="<c:url value='/h2-console'/>" class="btn btn-info" target="_blank">H2 Database Console</a>
            </div>
        </div>

        <div style="text-align: center; margin-top: 30px; color: #6c757d;">
            <p>Spring Boot CRUD Application - Student Course Management</p>
            <p style="font-size: 0.9em; margin-top: 5px;">Developed with Spring Boot, JPA, and JSP</p>
        </div>
    </div>
</body>
</html>

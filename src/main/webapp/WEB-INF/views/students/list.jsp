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
            <h1>👨‍🎓 ${pageTitle}</h1>
            <p>View and manage all students</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/students/new'/>">+ Add Student</a>
            <a href="<c:url value='/courses'/>">📚 Courses</a>
            <a href="<c:url value='/students/with-courses'/>">🔗 Enrollments</a>
        </div>

        <!-- Success/Error Messages -->
        <c:if test="${not empty successMessage}">
            <div class="alert alert-success">
                ✓ ${successMessage}
            </div>
        </c:if>

        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">
                ✗ ${errorMessage}
            </div>
        </c:if>

        <!-- Students Table -->
        <div class="table-container">
            <c:choose>
                <c:when test="${not empty students}">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Name</th>
                                <th>Email</th>
                                <th>Phone</th>
                                <th>Major</th>
                                <th>Enrollment Year</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="student" items="${students}">
                                <tr>
                                    <td>${student.id}</td>
                                    <td>${student.name}</td>
                                    <td>${student.email}</td>
                                    <td>${student.phone}</td>
                                    <td>${student.major}</td>
                                    <td>${student.enrollmentYear}</td>
                                    <td>
                                        <a href="<c:url value='/students/view/${student.id}'/>" 
                                           class="btn btn-info btn-sm">View</a>
                                        <a href="<c:url value='/students/edit/${student.id}'/>" 
                                           class="btn btn-warning btn-sm">Edit</a>
                                        <a href="<c:url value='/students/delete/${student.id}'/>" 
                                           class="btn btn-danger btn-sm"
                                           onclick="return confirm('Are you sure you want to delete this student?')">Delete</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <h3>No Students Found</h3>
                        <p>Start by adding a new student to the system.</p>
                        <a href="<c:url value='/students/new'/>" class="btn btn-primary">+ Add First Student</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <div style="margin-top: 20px;">
            <p><strong>Total Students:</strong> ${students.size()}</p>
        </div>
    </div>
</body>
</html>

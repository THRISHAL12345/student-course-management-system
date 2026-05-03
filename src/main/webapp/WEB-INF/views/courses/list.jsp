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
            <h1>📚 ${pageTitle}</h1>
            <p>View and manage all courses</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/courses/new'/>">+ Add Course</a>
            <a href="<c:url value='/students'/>">👨‍🎓 Students</a>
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

        <!-- Courses Table -->
        <div class="table-container">
            <c:choose>
                <c:when test="${not empty courses}">
                    <table>
                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Course Code</th>
                                <th>Course Name</th>
                                <th>Instructor</th>
                                <th>Credit Hours</th>
                                <th>Description</th>
                                <th>Actions</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="course" items="${courses}">
                                <tr>
                                    <td>${course.id}</td>
                                    <td><strong>${course.courseCode}</strong></td>
                                    <td>${course.courseName}</td>
                                    <td>${course.instructor}</td>
                                    <td>${course.creditHours}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${not empty course.description}">
                                                ${course.description.length() > 50 ? course.description.substring(0, 50).concat('...') : course.description}
                                            </c:when>
                                            <c:otherwise>N/A</c:otherwise>
                                        </c:choose>
                                    </td>
                                    <td>
                                        <a href="<c:url value='/courses/view/${course.id}'/>" 
                                           class="btn btn-info btn-sm">View</a>
                                        <a href="<c:url value='/courses/edit/${course.id}'/>" 
                                           class="btn btn-warning btn-sm">Edit</a>
                                        <a href="<c:url value='/courses/delete/${course.id}'/>" 
                                           class="btn btn-danger btn-sm"
                                           onclick="return confirm('Are you sure you want to delete this course?')">Delete</a>
                                    </td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <h3>No Courses Found</h3>
                        <p>Start by adding a new course to the system.</p>
                        <a href="<c:url value='/courses/new'/>" class="btn btn-primary">+ Add First Course</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <div style="margin-top: 20px;">
            <p><strong>Total Courses:</strong> ${courses.size()}</p>
        </div>
    </div>
</body>
</html>

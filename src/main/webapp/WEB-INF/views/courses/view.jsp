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
            <p>View course information and enrolled students</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/courses'/>">← Back to Courses</a>
            <a href="<c:url value='/courses/edit/${course.id}'/>">✏️ Edit Course</a>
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

        <!-- Course Information -->
        <div class="card">
            <div class="card-header">Course Information</div>
            <div class="card-body">
                <div class="info-row">
                    <div class="info-label">Course ID:</div>
                    <div class="info-value">${course.id}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Course Code:</div>
                    <div class="info-value"><strong>${course.courseCode}</strong></div>
                </div>
                <div class="info-row">
                    <div class="info-label">Course Name:</div>
                    <div class="info-value">${course.courseName}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Description:</div>
                    <div class="info-value">${not empty course.description ? course.description : 'N/A'}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Credit Hours:</div>
                    <div class="info-value">${not empty course.creditHours ? course.creditHours : 'N/A'}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Instructor:</div>
                    <div class="info-value">${not empty course.instructor ? course.instructor : 'N/A'}</div>
                </div>
            </div>
        </div>

        <!-- Enrolled Students -->
        <div class="card">
            <div class="card-header">Enrolled Students (${enrolledStudents.size()})</div>
            <div class="table-container">
                <c:choose>
                    <c:when test="${not empty enrolledStudents}">
                        <table>
                            <thead>
                                <tr>
                                    <th>Student ID</th>
                                    <th>Name</th>
                                    <th>Email</th>
                                    <th>Major</th>
                                    <th>Enrollment Year</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="student" items="${enrolledStudents}">
                                    <tr>
                                        <td>${student.id}</td>
                                        <td>${student.name}</td>
                                        <td>${student.email}</td>
                                        <td>${student.major}</td>
                                        <td>${student.enrollmentYear}</td>
                                        <td>
                                            <a href="<c:url value='/students/view/${student.id}'/>" 
                                               class="btn btn-info btn-sm">View Student</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state">
                            <p>No students are enrolled in this course yet.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>
    </div>
</body>
</html>

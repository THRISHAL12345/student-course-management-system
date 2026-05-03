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
            <h1>🔗 ${pageTitle}</h1>
            <p>View all student-course enrollments using INNER JOIN</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/students'/>">👨‍🎓 Students</a>
            <a href="<c:url value='/courses'/>">📚 Courses</a>
        </div>

        <div style="background-color: #e7f3ff; padding: 15px; border-radius: 5px; margin-bottom: 20px; border-left: 4px solid #2196F3;">
            <strong>ℹ️ INNER JOIN Query:</strong> This page demonstrates the custom INNER JOIN query between Student and Course entities.
            <br>The query retrieves all students who are enrolled in at least one course.
        </div>

        <!-- Student-Course Details Table -->
        <div class="table-container">
            <c:choose>
                <c:when test="${not empty studentCourseDetails}">
                    <table>
                        <thead>
                            <tr>
                                <th>Student Name</th>
                                <th>Student Email</th>
                                <th>Course Name</th>
                                <th>Course Code</th>
                                <th>Instructor</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="detail" items="${studentCourseDetails}">
                                <tr>
                                    <td>${detail[0]}</td>
                                    <td>${detail[1]}</td>
                                    <td>${detail[2]}</td>
                                    <td>${detail[3]}</td>
                                    <td>${detail[4]}</td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                    
                    <div style="margin-top: 20px;">
                        <p><strong>Total Enrollments:</strong> ${studentCourseDetails.size()}</p>
                    </div>
                </c:when>
                <c:otherwise>
                    <div class="empty-state">
                        <h3>No Enrollments Found</h3>
                        <p>No students are currently enrolled in any courses.</p>
                        <p>Start by enrolling students in courses from the student detail page.</p>
                        <a href="<c:url value='/students'/>" class="btn btn-primary">View Students</a>
                    </div>
                </c:otherwise>
            </c:choose>
        </div>

        <div class="card" style="margin-top: 30px;">
            <div class="card-header">About This Query</div>
            <div class="card-body">
                <p><strong>JPQL Query Used:</strong></p>
                <pre style="background-color: #f8f9fa; padding: 15px; border-radius: 5px; overflow-x: auto;">
SELECT s.name, s.email, c.courseName, c.courseCode, c.instructor 
FROM Student s INNER JOIN s.courses c 
ORDER BY s.name, c.courseName
                </pre>
                <p style="margin-top: 15px;">
                    This query performs an <strong>INNER JOIN</strong> between the Student and Course entities through 
                    the many-to-many relationship. It returns only the students who have at least one course enrollment 
                    and displays each student-course pairing.
                </p>
            </div>
        </div>
    </div>
</body>
</html>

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
            <p>View student information and enrolled courses</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/students'/>">← Back to Students</a>
            <a href="<c:url value='/students/edit/${student.id}'/>">✏️ Edit Student</a>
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

        <!-- Student Information -->
        <div class="card">
            <div class="card-header">Student Information</div>
            <div class="card-body">
                <div class="info-row">
                    <div class="info-label">Student ID:</div>
                    <div class="info-value">${student.id}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Full Name:</div>
                    <div class="info-value">${student.name}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Email:</div>
                    <div class="info-value">${student.email}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Phone:</div>
                    <div class="info-value">${not empty student.phone ? student.phone : 'N/A'}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Major:</div>
                    <div class="info-value">${not empty student.major ? student.major : 'N/A'}</div>
                </div>
                <div class="info-row">
                    <div class="info-label">Enrollment Year:</div>
                    <div class="info-value">${not empty student.enrollmentYear ? student.enrollmentYear : 'N/A'}</div>
                </div>
            </div>
        </div>

        <!-- Enrolled Courses -->
        <div class="card">
            <div class="card-header">Enrolled Courses (${enrolledCourses.size()})</div>
            <div class="table-container">
                <c:choose>
                    <c:when test="${not empty enrolledCourses}">
                        <table>
                            <thead>
                                <tr>
                                    <th>Course Code</th>
                                    <th>Course Name</th>
                                    <th>Instructor</th>
                                    <th>Credit Hours</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="course" items="${enrolledCourses}">
                                    <tr>
                                        <td>${course.courseCode}</td>
                                        <td>${course.courseName}</td>
                                        <td>${course.instructor}</td>
                                        <td>${course.creditHours}</td>
                                        <td>
                                            <a href="<c:url value='/courses/view/${course.id}'/>" 
                                               class="btn btn-info btn-sm">View Course</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </c:when>
                    <c:otherwise>
                        <div class="empty-state">
                            <p>This student is not enrolled in any courses yet.</p>
                        </div>
                    </c:otherwise>
                </c:choose>
            </div>
        </div>

        <!-- Enroll in Course -->
        <div class="card">
            <div class="card-header">Enroll in a Course</div>
            <div class="form-container">
                <form method="post" id="enrollForm">
                    <div class="form-group">
                        <label for="courseId">Select Course to Enroll:</label>
                        <select id="courseId" name="courseId" class="form-control" required>
                            <option value="">-- Select a Course --</option>
                            <c:forEach var="course" items="${availableCourses}">
                                <option value="${course.id}">
                                    ${course.courseCode} - ${course.courseName} (${course.instructor})
                                </option>
                            </c:forEach>
                        </select>
                    </div>
                    <button type="button" onclick="enrollStudent()" class="btn btn-success">
                        ✓ Enroll Student
                    </button>
                </form>
            </div>
        </div>
    </div>

    <script>
        function enrollStudent() {
            var courseId = document.getElementById('courseId').value;
            if (!courseId) {
                alert('Please select a course');
                return;
            }
            
            if (confirm('Are you sure you want to enroll this student in the selected course?')) {
                var form = document.getElementById('enrollForm');
                form.action = '/students/${student.id}/enroll/' + courseId;
                form.submit();
            }
        }
    </script>
</body>
</html>

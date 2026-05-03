<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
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
            <p>${course.id == null ? 'Add a new course to the system' : 'Update course information'}</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/courses'/>">← Back to Courses</a>
            <a href="<c:url value='/students'/>">👨‍🎓 Students</a>
        </div>

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">
                ✗ ${errorMessage}
            </div>
        </c:if>

        <!-- Course Form -->
        <div class="form-container">
            <form:form method="post" 
                       action="${course.id == null ? '/courses' : '/courses/update/'.concat(course.id)}"
                       modelAttribute="course">
                
                <div class="form-group">
                    <label for="courseCode">Course Code *</label>
                    <form:input path="courseCode" 
                               id="courseCode" 
                               class="form-control ${not empty error && error.hasFieldErrors('courseCode') ? 'error' : ''}" 
                               placeholder="e.g., CS101, MATH201"
                               required="required"/>
                    <form:errors path="courseCode" cssClass="error-message"/>
                </div>

                <div class="form-group">
                    <label for="courseName">Course Name *</label>
                    <form:input path="courseName" 
                               id="courseName" 
                               class="form-control ${not empty error && error.hasFieldErrors('courseName') ? 'error' : ''}" 
                               placeholder="Enter course name"
                               required="required"/>
                    <form:errors path="courseName" cssClass="error-message"/>
                </div>

                <div class="form-group">
                    <label for="description">Description</label>
                    <form:textarea path="description" 
                                  id="description" 
                                  class="form-control" 
                                  placeholder="Enter course description"
                                  rows="4"/>
                </div>

                <div class="form-group">
                    <label for="creditHours">Credit Hours</label>
                    <form:input path="creditHours" 
                               type="number"
                               id="creditHours" 
                               class="form-control" 
                               placeholder="3"
                               min="1"
                               max="12"/>
                </div>

                <div class="form-group">
                    <label for="instructor">Instructor</label>
                    <form:input path="instructor" 
                               id="instructor" 
                               class="form-control" 
                               placeholder="e.g., Dr. John Smith"/>
                </div>

                <div style="margin-top: 30px; display: flex; gap: 10px;">
                    <button type="submit" class="btn btn-success">
                        ${course.id == null ? '✓ Create Course' : '✓ Update Course'}
                    </button>
                    <a href="<c:url value='/courses'/>" class="btn btn-danger">✗ Cancel</a>
                </div>
            </form:form>
        </div>

        <div style="margin-top: 20px; padding: 15px; background-color: #f8f9fa; border-radius: 5px;">
            <p><strong>Note:</strong> Fields marked with * are required.</p>
        </div>
    </div>
</body>
</html>

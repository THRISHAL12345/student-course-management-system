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
            <h1>👨‍🎓 ${pageTitle}</h1>
            <p>${student.id == null ? 'Add a new student to the system' : 'Update student information'}</p>
        </div>

        <div class="nav-menu">
            <a href="<c:url value='/'/>">🏠 Home</a>
            <a href="<c:url value='/students'/>">← Back to Students</a>
            <a href="<c:url value='/courses'/>">📚 Courses</a>
        </div>

        <!-- Error Message -->
        <c:if test="${not empty errorMessage}">
            <div class="alert alert-error">
                ✗ ${errorMessage}
            </div>
        </c:if>

        <!-- Student Form -->
        <div class="form-container">
            <form:form method="post" 
                       action="${student.id == null ? '/students' : '/students/update/'.concat(student.id)}"
                       modelAttribute="student">
                
                <div class="form-group">
                    <label for="name">Full Name *</label>
                    <form:input path="name" 
                               id="name" 
                               class="form-control ${not empty error && error.hasFieldErrors('name') ? 'error' : ''}" 
                               placeholder="Enter student's full name"
                               required="required"/>
                    <form:errors path="name" cssClass="error-message"/>
                </div>

                <div class="form-group">
                    <label for="email">Email Address *</label>
                    <form:input path="email" 
                               type="email"
                               id="email" 
                               class="form-control ${not empty error && error.hasFieldErrors('email') ? 'error' : ''}" 
                               placeholder="student@example.com"
                               required="required"/>
                    <form:errors path="email" cssClass="error-message"/>
                </div>

                <div class="form-group">
                    <label for="phone">Phone Number</label>
                    <form:input path="phone" 
                               id="phone" 
                               class="form-control" 
                               placeholder="+1-234-567-8900"/>
                </div>

                <div class="form-group">
                    <label for="major">Major</label>
                    <form:input path="major" 
                               id="major" 
                               class="form-control" 
                               placeholder="e.g., Computer Science, Business Administration"/>
                </div>

                <div class="form-group">
                    <label for="enrollmentYear">Enrollment Year</label>
                    <form:input path="enrollmentYear" 
                               type="number"
                               id="enrollmentYear" 
                               class="form-control" 
                               placeholder="2024"
                               min="1900"
                               max="2100"/>
                </div>

                <div style="margin-top: 30px; display: flex; gap: 10px;">
                    <button type="submit" class="btn btn-success">
                        ${student.id == null ? '✓ Create Student' : '✓ Update Student'}
                    </button>
                    <a href="<c:url value='/students'/>" class="btn btn-danger">✗ Cancel</a>
                </div>
            </form:form>
        </div>

        <div style="margin-top: 20px; padding: 15px; background-color: #f8f9fa; border-radius: 5px;">
            <p><strong>Note:</strong> Fields marked with * are required.</p>
        </div>
    </div>
</body>
</html>

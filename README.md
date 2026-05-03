# Student Course Management System

A comprehensive Spring Boot application for managing students, courses, and enrollments with full CRUD operations.

## 📋 Project Overview

This project is a web-based Student Course Management System built using Spring Boot, JPA/Hibernate, and JSP. It demonstrates the implementation of:
- **Two entities**: Student and Course with a Many-to-Many relationship
- **CRUD operations**: Create, Read, and Update for both entities
- **Custom queries**: INNER JOIN queries between entities
- **Responsive UI**: User-friendly JSP pages with CSS styling
- **Unit testing**: Comprehensive tests for Repository and Service layers
- **Exception handling**: Proper error handling for data integrity violations

## 🎯 Features

### Student Management
- ✅ View all students
- ✅ Add new students
- ✅ Update student information
- ✅ View student details with enrolled courses
- ✅ Enroll students in courses
- ✅ Delete students

### Course Management
- ✅ View all courses
- ✅ Add new courses
- ✅ Update course information
- ✅ View course details with enrolled students
- ✅ Delete courses

### Advanced Features
- ✅ INNER JOIN query demonstration showing student-course relationships
- ✅ Email uniqueness validation for students
- ✅ Course code uniqueness validation
- ✅ Many-to-Many relationship management
- ✅ Sample data initialization (10 students, 10 courses)

## 🏗️ Technology Stack

- **Backend**: Spring Boot 3.1.5
- **Language**: Java 17
- **ORM**: Spring Data JPA / Hibernate
- **Database**: H2 (In-memory)
- **View Technology**: JSP with JSTL
- **Build Tool**: Maven
- **Testing**: JUnit 5, Mockito, AssertJ
- **CSS**: Custom styling for responsive design

## 📊 Entity Relationship Design

### Student Entity
```java
- id (Long) - Primary Key
- name (String) - Required
- email (String) - Required, Unique
- phone (String)
- major (String)
- enrollmentYear (Integer)
- courses (List<Course>) - Many-to-Many relationship
```

### Course Entity
```java
- id (Long) - Primary Key
- courseCode (String) - Required, Unique
- courseName (String) - Required
- description (String)
- creditHours (Integer)
- instructor (String)
- students (List<Student>) - Many-to-Many relationship
```

### Relationship
- **Many-to-Many**: A student can enroll in multiple courses, and a course can have multiple students
- **Join Table**: `student_courses` (student_id, course_id)

## 📁 Project Structure

```
sgaspringboot/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentcourse/
│   │   │   ├── StudentCourseApplication.java (Main class)
│   │   │   ├── config/
│   │   │   │   └── DataInitializer.java (Sample data loader)
│   │   │   ├── entity/
│   │   │   │   ├── Student.java
│   │   │   │   └── Course.java
│   │   │   ├── repository/
│   │   │   │   ├── StudentRepository.java
│   │   │   │   └── CourseRepository.java
│   │   │   ├── service/
│   │   │   │   ├── StudentService.java
│   │   │   │   └── CourseService.java
│   │   │   └── controller/
│   │   │       ├── HomeController.java
│   │   │       ├── StudentController.java
│   │   │       └── CourseController.java
│   │   ├── resources/
│   │   │   └── application.properties
│   │   └── webapp/
│   │       ├── WEB-INF/views/
│   │       │   ├── home.jsp
│   │       │   ├── students/ (list.jsp, form.jsp, view.jsp, with-courses.jsp)
│   │       │   └── courses/ (list.jsp, form.jsp, view.jsp)
│   │       └── css/
│   │           └── style.css
│   └── test/
│       └── java/com/example/studentcourse/
│           ├── repository/
│           │   ├── StudentRepositoryTest.java
│           │   └── CourseRepositoryTest.java
│           └── service/
│               └── StudentServiceTest.java
└── pom.xml
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation Steps

1. **Clone or download the project**
   ```bash
   cd sgaspringboot
   ```

2. **Build the project**
   ```bash
   mvn clean install
   ```

3. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**
   - Open browser and navigate to: `http://localhost:8080`
   - H2 Console (for database inspection): `http://localhost:8080/h2-console`
     - JDBC URL: `jdbc:h2:mem:studentcoursedb`
     - Username: `sa`
     - Password: (leave blank)

## 🧪 Running Tests

### Run all tests
```bash
mvn test
```

### Run specific test class
```bash
mvn test -Dtest=StudentRepositoryTest
mvn test -Dtest=CourseRepositoryTest
mvn test -Dtest=StudentServiceTest
```

## 📝 API Endpoints / URLs

### Home
- `GET /` - Home page with navigation

### Students
- `GET /students` - List all students
- `GET /students/new` - Show create student form
- `POST /students` - Create new student
- `GET /students/view/{id}` - View student details
- `GET /students/edit/{id}` - Show edit student form
- `POST /students/update/{id}` - Update student
- `GET /students/delete/{id}` - Delete student
- `POST /students/{studentId}/enroll/{courseId}` - Enroll student in course
- `GET /students/with-courses` - Show INNER JOIN results

### Courses
- `GET /courses` - List all courses
- `GET /courses/new` - Show create course form
- `POST /courses` - Create new course
- `GET /courses/view/{id}` - View course details
- `GET /courses/edit/{id}` - Show edit course form
- `POST /courses/update/{id}` - Update course
- `GET /courses/delete/{id}` - Delete course

## 🔍 Custom Queries Demonstrated

### 1. Find Students with Courses (INNER JOIN)
```java
@Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c")
List<Student> findStudentsWithCourses();
```

### 2. Find Student-Course Details (INNER JOIN)
```java
@Query("SELECT s.name, s.email, c.courseName, c.courseCode, c.instructor " +
       "FROM Student s INNER JOIN s.courses c " +
       "ORDER BY s.name, c.courseName")
List<Object[]> findStudentCourseDetails();
```

### 3. Find Students by Course ID (INNER JOIN)
```java
@Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c WHERE c.id = :courseId")
List<Student> findStudentsByCourseId(@Param("courseId") Long courseId);
```

## ⚠️ Exception Handling

The application handles the following scenarios:

1. **Duplicate Email**: Prevents creating/updating students with existing emails
2. **Duplicate Course Code**: Prevents creating/updating courses with existing codes
3. **Already Enrolled**: Prevents enrolling a student in the same course twice
4. **Entity Not Found**: Handles missing student/course records gracefully
5. **Validation Errors**: Displays user-friendly error messages for invalid input

## 🎨 UI Features

- **Responsive Design**: Works on desktop, tablet, and mobile devices
- **Modern Styling**: Gradient backgrounds, card layouts, and smooth animations
- **User Feedback**: Success and error messages for all operations
- **Intuitive Navigation**: Easy-to-use menu system
- **Data Display**: Clean tables and detail views
- **Form Validation**: Client-side and server-side validation

## 📊 Sample Data

The application comes pre-loaded with:
- **10 Students** across various majors (Computer Science, Mathematics, Engineering, etc.)
- **10 Courses** covering different subjects (Programming, Calculus, Physics, etc.)
- **Pre-configured Enrollments** to demonstrate the Many-to-Many relationship

## 🧩 Key Implementation Details

### Repository Layer
- Extends `JpaRepository` for standard CRUD operations
- Custom JPQL queries with `@Query` annotation
- INNER JOIN queries for relationship navigation

### Service Layer
- Business logic separation
- Transaction management with `@Transactional`
- Exception handling for data integrity
- Validation logic

### Controller Layer
- MVC pattern implementation
- Request mapping with `@GetMapping` and `@PostMapping`
- Model binding with `@ModelAttribute`
- Flash attributes for redirect messages

### View Layer
- JSP with JSTL tags
- Spring Form tags for binding
- Responsive CSS styling
- JavaScript for client-side interactions

## 🔧 Configuration

### Database Configuration (`application.properties`)
```properties
spring.datasource.url=jdbc:h2:mem:studentcoursedb
spring.jpa.hibernate.ddl-auto=create-drop
spring.h2.console.enabled=true
```

### JSP Configuration
```properties
spring.mvc.view.prefix=/WEB-INF/views/
spring.mvc.view.suffix=.jsp
```

## 🐛 Troubleshooting

### JSP Pages Not Loading
- Ensure Tomcat Jasper dependency is included
- Check view prefix/suffix in application.properties
- Verify JSP files are in correct location

### Database Not Initializing
- Check DataInitializer component is being scanned
- Verify H2 dependency is included
- Check application logs for errors

### CSS Not Loading
- Ensure static resources path is correct
- Check browser console for 404 errors
- Clear browser cache

## 🎓 Project Grading Criteria Coverage

✅ **Entities and Relationships (10%)**: Properly defined Student and Course entities with Many-to-Many relationship

✅ **CRUD Operations (30%)**: Complete Create, Read, and Update operations for both entities

✅ **Spring Boot Components (30%)**: Proper use of Repository, Service, and Controller layers

✅ **User Interface (10%)**: Professional JSP pages with CSS styling and intuitive design

✅ **Testing and Validation (10%)**: Comprehensive unit tests and exception handling

✅ **Documentation (10%)**: Detailed README with architecture, implementation, and usage instructions

## 📸 Screenshots

Screenshots showing the application functionality should be included in the documentation:
1. Home page
2. Student list view
3. Add/Edit student form
4. Student detail with enrolled courses
5. Course list view
6. Add/Edit course form
7. Course detail with enrolled students
8. INNER JOIN results page
9. Success/Error messages
10. H2 Database console

## 🤝 Contributing

This is an educational project. Feel free to:
- Report bugs
- Suggest improvements
- Fork and enhance

## 📄 License

This project is created for educational purposes.

## 👨‍💻 Author

Developed as a Spring Boot CRUD application project demonstrating:
- Entity relationship design
- Repository patterns
- Service layer architecture
- MVC pattern implementation
- JSP view technology
- Unit testing with JUnit and Mockito

## 📞 Support

For issues or questions:
1. Check the troubleshooting section
2. Review the code comments
3. Examine the test cases for usage examples

---

**Note**: This application uses an in-memory H2 database. All data will be lost when the application stops. For production use, configure a persistent database like MySQL or PostgreSQL.

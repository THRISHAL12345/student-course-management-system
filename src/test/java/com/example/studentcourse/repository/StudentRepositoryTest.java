package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    private Student student1;
    private Student student2;
    private Course course1;
    private Course course2;

    @BeforeEach
    void setUp() {
        // Create test students
        student1 = new Student("John Doe", "john.doe@test.edu", "+1-555-0001", "Computer Science", 2021);
        student2 = new Student("Jane Smith", "jane.smith@test.edu", "+1-555-0002", "Mathematics", 2022);

        // Create test courses
        course1 = new Course("CS101", "Introduction to Programming", "Basic programming", 3, "Dr. Smith");
        course2 = new Course("MATH101", "Calculus I", "Basic calculus", 4, "Dr. Johnson");

        entityManager.persist(course1);
        entityManager.persist(course2);
        entityManager.flush();
    }

    @Test
    void testFindByEmail() {
        // Given
        entityManager.persist(student1);
        entityManager.flush();

        // When
        Optional<Student> found = studentRepository.findByEmail("john.doe@test.edu");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindByEmail_NotFound() {
        // When
        Optional<Student> found = studentRepository.findByEmail("nonexistent@test.edu");

        // Then
        assertThat(found).isEmpty();
    }

    @Test
    void testFindByMajor() {
        // Given
        entityManager.persist(student1);
        entityManager.persist(student2);
        entityManager.flush();

        // When
        List<Student> csStudents = studentRepository.findByMajor("Computer Science");

        // Then
        assertThat(csStudents).hasSize(1);
        assertThat(csStudents.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindByEnrollmentYear() {
        // Given
        entityManager.persist(student1);
        entityManager.persist(student2);
        entityManager.flush();

        // When
        List<Student> students2021 = studentRepository.findByEnrollmentYear(2021);

        // Then
        assertThat(students2021).hasSize(1);
        assertThat(students2021.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindStudentsWithCourses() {
        // Given
        student1.addCourse(course1);
        entityManager.persist(student1);
        entityManager.persist(student2); // No courses
        entityManager.flush();

        // When
        List<Student> studentsWithCourses = studentRepository.findStudentsWithCourses();

        // Then
        assertThat(studentsWithCourses).hasSize(1);
        assertThat(studentsWithCourses.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindStudentsByCourseId() {
        // Given
        student1.addCourse(course1);
        student2.addCourse(course1);
        entityManager.persist(student1);
        entityManager.persist(student2);
        entityManager.flush();

        // When
        List<Student> enrolledStudents = studentRepository.findStudentsByCourseId(course1.getId());

        // Then
        assertThat(enrolledStudents).hasSize(2);
    }

    @Test
    void testFindStudentsByCourseCode() {
        // Given
        student1.addCourse(course1);
        entityManager.persist(student1);
        entityManager.flush();

        // When
        List<Student> enrolledStudents = studentRepository.findStudentsByCourseCode("CS101");

        // Then
        assertThat(enrolledStudents).hasSize(1);
        assertThat(enrolledStudents.get(0).getName()).isEqualTo("John Doe");
    }

    @Test
    void testSaveStudent() {
        // When
        Student saved = studentRepository.save(student1);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getName()).isEqualTo("John Doe");
    }

    @Test
    void testFindAllStudents() {
        // Given
        entityManager.persist(student1);
        entityManager.persist(student2);
        entityManager.flush();

        // When
        List<Student> students = studentRepository.findAll();

        // Then
        assertThat(students).hasSize(2);
    }

    @Test
    void testDeleteStudent() {
        // Given
        entityManager.persist(student1);
        entityManager.flush();
        Long studentId = student1.getId();

        // When
        studentRepository.deleteById(studentId);

        // Then
        Optional<Student> deleted = studentRepository.findById(studentId);
        assertThat(deleted).isEmpty();
    }
}

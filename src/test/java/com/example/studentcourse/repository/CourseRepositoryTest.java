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
class CourseRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private CourseRepository courseRepository;

    private Course course1;
    private Course course2;
    private Student student1;
    private Student student2;

    @BeforeEach
    void setUp() {
        // Create test courses
        course1 = new Course("CS101", "Introduction to Programming", "Basic programming", 3, "Dr. Smith");
        course2 = new Course("MATH101", "Calculus I", "Basic calculus", 4, "Dr. Johnson");

        // Create test students
        student1 = new Student("John Doe", "john.doe@test.edu", "+1-555-0001", "Computer Science", 2021);
        student2 = new Student("Jane Smith", "jane.smith@test.edu", "+1-555-0002", "Mathematics", 2022);
    }

    @Test
    void testFindByCourseCode() {
        // Given
        entityManager.persist(course1);
        entityManager.flush();

        // When
        Optional<Course> found = courseRepository.findByCourseCode("CS101");

        // Then
        assertThat(found).isPresent();
        assertThat(found.get().getCourseName()).isEqualTo("Introduction to Programming");
    }

    @Test
    void testFindByCourseCode_NotFound() {
        // When
        Optional<Course> found = courseRepository.findByCourseCode("NONEXISTENT");

        // Then
        assertThat(found).isEmpty();
    }

    @Test
    void testFindByInstructor() {
        // Given
        entityManager.persist(course1);
        entityManager.persist(course2);
        entityManager.flush();

        // When
        List<Course> courses = courseRepository.findByInstructor("Dr. Smith");

        // Then
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void testFindByCreditHours() {
        // Given
        entityManager.persist(course1);
        entityManager.persist(course2);
        entityManager.flush();

        // When
        List<Course> courses = courseRepository.findByCreditHours(3);

        // Then
        assertThat(courses).hasSize(1);
        assertThat(courses.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void testFindCoursesWithStudents() {
        // Given
        entityManager.persist(student1);
        entityManager.persist(student2);
        entityManager.flush();

        student1.addCourse(course1);
        entityManager.persist(course1);
        entityManager.persist(course2); // No students
        entityManager.flush();

        // When
        List<Course> coursesWithStudents = courseRepository.findCoursesWithStudents();

        // Then
        assertThat(coursesWithStudents).hasSize(1);
        assertThat(coursesWithStudents.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void testFindCoursesByStudentId() {
        // Given
        entityManager.persist(student1);
        entityManager.flush();

        student1.addCourse(course1);
        student1.addCourse(course2);
        entityManager.persist(course1);
        entityManager.persist(course2);
        entityManager.flush();

        // When
        List<Course> enrolledCourses = courseRepository.findCoursesByStudentId(student1.getId());

        // Then
        assertThat(enrolledCourses).hasSize(2);
    }

    @Test
    void testFindCoursesByStudentEmail() {
        // Given
        entityManager.persist(student1);
        entityManager.flush();

        student1.addCourse(course1);
        entityManager.persist(course1);
        entityManager.flush();

        // When
        List<Course> enrolledCourses = courseRepository.findCoursesByStudentEmail("john.doe@test.edu");

        // Then
        assertThat(enrolledCourses).hasSize(1);
        assertThat(enrolledCourses.get(0).getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void testFindStudentCourseDetails() {
        // Given
        entityManager.persist(student1);
        entityManager.flush();

        student1.addCourse(course1);
        entityManager.persist(course1);
        entityManager.flush();

        // When
        List<Object[]> details = courseRepository.findStudentCourseDetails();

        // Then
        assertThat(details).isNotEmpty();
        assertThat(details.get(0)[0]).isEqualTo("John Doe"); // Student name
        assertThat(details.get(0)[2]).isEqualTo("Introduction to Programming"); // Course name
    }

    @Test
    void testSaveCourse() {
        // When
        Course saved = courseRepository.save(course1);

        // Then
        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getCourseCode()).isEqualTo("CS101");
    }

    @Test
    void testFindAllCourses() {
        // Given
        entityManager.persist(course1);
        entityManager.persist(course2);
        entityManager.flush();

        // When
        List<Course> courses = courseRepository.findAll();

        // Then
        assertThat(courses).hasSize(2);
    }

    @Test
    void testDeleteCourse() {
        // Given
        entityManager.persist(course1);
        entityManager.flush();
        Long courseId = course1.getId();

        // When
        courseRepository.deleteById(courseId);

        // Then
        Optional<Course> deleted = courseRepository.findById(courseId);
        assertThat(deleted).isEmpty();
    }
}

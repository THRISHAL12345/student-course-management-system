package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    /**
     * Find course by course code
     */
    Optional<Course> findByCourseCode(String courseCode);

    /**
     * Find courses by instructor
     */
    List<Course> findByInstructor(String instructor);

    /**
     * Find courses by credit hours
     */
    List<Course> findByCreditHours(Integer creditHours);

    /**
     * Custom query to find courses with enrolled students using INNER JOIN
     * This returns courses that have at least one student enrolled
     */
    @Query("SELECT DISTINCT c FROM Course c INNER JOIN c.students s")
    List<Course> findCoursesWithStudents();

    /**
     * Custom query to find courses enrolled by a specific student using INNER JOIN
     */
    @Query("SELECT DISTINCT c FROM Course c INNER JOIN c.students s WHERE s.id = :studentId")
    List<Course> findCoursesByStudentId(@Param("studentId") Long studentId);

    /**
     * Custom query to find courses by student email using INNER JOIN
     */
    @Query("SELECT DISTINCT c FROM Course c INNER JOIN c.students s WHERE s.email = :email")
    List<Course> findCoursesByStudentEmail(@Param("email") String email);

    /**
     * Custom query to get course enrollment count
     */
    @Query("SELECT c.courseName, COUNT(s) FROM Course c LEFT JOIN c.students s GROUP BY c.courseName")
    List<Object[]> getEnrollmentCountByCourse();

    /**
     * Custom JPQL query with INNER JOIN to get student-course details
     * This demonstrates the required inner join between both entities
     */
    @Query("SELECT s.name, s.email, c.courseName, c.courseCode, c.instructor " +
           "FROM Student s INNER JOIN s.courses c " +
           "ORDER BY s.name, c.courseName")
    List<Object[]> findStudentCourseDetails();
}

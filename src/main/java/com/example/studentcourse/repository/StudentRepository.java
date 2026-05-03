package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    /**
     * Find student by email
     */
    Optional<Student> findByEmail(String email);

    /**
     * Find students by major
     */
    List<Student> findByMajor(String major);

    /**
     * Find students by enrollment year
     */
    List<Student> findByEnrollmentYear(Integer year);

    /**
     * Custom query to find students with their enrolled courses using INNER JOIN
     * This returns students who are enrolled in at least one course
     */
    @Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c")
    List<Student> findStudentsWithCourses();

    /**
     * Custom query to find students enrolled in a specific course using INNER JOIN
     */
    @Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c WHERE c.id = :courseId")
    List<Student> findStudentsByCourseId(@Param("courseId") Long courseId);

    /**
     * Custom query to find students by course code using INNER JOIN
     */
    @Query("SELECT DISTINCT s FROM Student s INNER JOIN s.courses c WHERE c.courseCode = :courseCode")
    List<Student> findStudentsByCourseCode(@Param("courseCode") String courseCode);

    /**
     * Custom query to get student count by major
     */
    @Query("SELECT s.major, COUNT(s) FROM Student s GROUP BY s.major")
    List<Object[]> countStudentsByMajor();
}

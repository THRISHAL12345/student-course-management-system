package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * Create a new course
     */
    public Course createCourse(Course course) {
        // Check if course code already exists
        Optional<Course> existingCourse = courseRepository.findByCourseCode(course.getCourseCode());
        if (existingCourse.isPresent()) {
            throw new IllegalArgumentException("Course with code " + course.getCourseCode() + " already exists");
        }
        return courseRepository.save(course);
    }

    /**
     * Get all courses
     */
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Get course by ID
     */
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    /**
     * Get course by course code
     */
    public Optional<Course> getCourseByCourseCode(String courseCode) {
        return courseRepository.findByCourseCode(courseCode);
    }

    /**
     * Update course
     */
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));

        // Check if course code is being changed to an existing code
        if (!course.getCourseCode().equals(courseDetails.getCourseCode())) {
            Optional<Course> existingCourse = courseRepository.findByCourseCode(courseDetails.getCourseCode());
            if (existingCourse.isPresent()) {
                throw new IllegalArgumentException("Course with code " + courseDetails.getCourseCode() + " already exists");
            }
        }

        course.setCourseCode(courseDetails.getCourseCode());
        course.setCourseName(courseDetails.getCourseName());
        course.setDescription(courseDetails.getDescription());
        course.setCreditHours(courseDetails.getCreditHours());
        course.setInstructor(courseDetails.getInstructor());

        return courseRepository.save(course);
    }

    /**
     * Delete course
     */
    public void deleteCourse(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
        courseRepository.delete(course);
    }

    /**
     * Get courses by instructor
     */
    public List<Course> getCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructor(instructor);
    }

    /**
     * Get courses by credit hours
     */
    public List<Course> getCoursesByCreditHours(Integer creditHours) {
        return courseRepository.findByCreditHours(creditHours);
    }

    /**
     * Get courses with enrolled students (using inner join)
     */
    public List<Course> getCoursesWithStudents() {
        return courseRepository.findCoursesWithStudents();
    }

    /**
     * Get courses by student ID
     */
    public List<Course> getCoursesByStudentId(Long studentId) {
        return courseRepository.findCoursesByStudentId(studentId);
    }

    /**
     * Get enrollment count by course
     */
    public List<Object[]> getEnrollmentCountByCourse() {
        return courseRepository.getEnrollmentCountByCourse();
    }
}

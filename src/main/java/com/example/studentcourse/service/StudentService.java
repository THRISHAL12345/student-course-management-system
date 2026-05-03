package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    /**
     * Create a new student
     */
    public Student createStudent(Student student) {
        // Check if email already exists
        Optional<Student> existingStudent = studentRepository.findByEmail(student.getEmail());
        if (existingStudent.isPresent()) {
            throw new IllegalArgumentException("Student with email " + student.getEmail() + " already exists");
        }
        return studentRepository.save(student);
    }

    /**
     * Get all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Get student by ID
     */
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    /**
     * Get student by email
     */
    public Optional<Student> getStudentByEmail(String email) {
        return studentRepository.findByEmail(email);
    }

    /**
     * Update student
     */
    public Student updateStudent(Long id, Student studentDetails) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));

        // Check if email is being changed to an existing email
        if (!student.getEmail().equals(studentDetails.getEmail())) {
            Optional<Student> existingStudent = studentRepository.findByEmail(studentDetails.getEmail());
            if (existingStudent.isPresent()) {
                throw new IllegalArgumentException("Student with email " + studentDetails.getEmail() + " already exists");
            }
        }

        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setPhone(studentDetails.getPhone());
        student.setMajor(studentDetails.getMajor());
        student.setEnrollmentYear(studentDetails.getEnrollmentYear());

        return studentRepository.save(student);
    }

    /**
     * Delete student
     */
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
        studentRepository.delete(student);
    }

    /**
     * Get students by major
     */
    public List<Student> getStudentsByMajor(String major) {
        return studentRepository.findByMajor(major);
    }

    /**
     * Get students by enrollment year
     */
    public List<Student> getStudentsByEnrollmentYear(Integer year) {
        return studentRepository.findByEnrollmentYear(year);
    }

    /**
     * Get students with courses (using inner join)
     */
    public List<Student> getStudentsWithCourses() {
        return studentRepository.findStudentsWithCourses();
    }

    /**
     * Get students enrolled in a specific course
     */
    public List<Student> getStudentsByCourseId(Long courseId) {
        return studentRepository.findStudentsByCourseId(courseId);
    }

    /**
     * Enroll student in a course
     */
    public Student enrollStudentInCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + courseId));

        // Check if student is already enrolled
        if (student.getCourses().contains(course)) {
            throw new IllegalArgumentException("Student is already enrolled in this course");
        }

        student.addCourse(course);
        return studentRepository.save(student);
    }

    /**
     * Remove student from a course
     */
    public Student removeStudentFromCourse(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + studentId));
        
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + courseId));

        student.removeCourse(course);
        return studentRepository.save(student);
    }

    /**
     * Get student-course details using inner join
     */
    public List<Object[]> getStudentCourseDetails() {
        return courseRepository.findStudentCourseDetails();
    }
}

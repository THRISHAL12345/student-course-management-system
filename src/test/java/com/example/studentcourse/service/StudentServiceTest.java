package com.example.studentcourse.service;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student1;
    private Student student2;
    private Course course1;

    @BeforeEach
    void setUp() {
        student1 = new Student("John Doe", "john.doe@test.edu", "+1-555-0001", "Computer Science", 2021);
        student1.setId(1L);

        student2 = new Student("Jane Smith", "jane.smith@test.edu", "+1-555-0002", "Mathematics", 2022);
        student2.setId(2L);

        course1 = new Course("CS101", "Introduction to Programming", "Basic programming", 3, "Dr. Smith");
        course1.setId(1L);
    }

    @Test
    void testCreateStudent_Success() {
        // Given
        when(studentRepository.findByEmail(student1.getEmail())).thenReturn(Optional.empty());
        when(studentRepository.save(any(Student.class))).thenReturn(student1);

        // When
        Student created = studentService.createStudent(student1);

        // Then
        assertThat(created).isNotNull();
        assertThat(created.getName()).isEqualTo("John Doe");
        verify(studentRepository).save(student1);
    }

    @Test
    void testCreateStudent_DuplicateEmail() {
        // Given
        when(studentRepository.findByEmail(student1.getEmail())).thenReturn(Optional.of(student2));

        // When & Then
        assertThatThrownBy(() -> studentService.createStudent(student1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");

        verify(studentRepository, never()).save(any());
    }

    @Test
    void testGetAllStudents() {
        // Given
        List<Student> students = Arrays.asList(student1, student2);
        when(studentRepository.findAll()).thenReturn(students);

        // When
        List<Student> result = studentService.getAllStudents();

        // Then
        assertThat(result).hasSize(2);
        verify(studentRepository).findAll();
    }

    @Test
    void testGetStudentById_Found() {
        // Given
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));

        // When
        Optional<Student> result = studentService.getStudentById(1L);

        // Then
        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("John Doe");
    }

    @Test
    void testGetStudentById_NotFound() {
        // Given
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        // When
        Optional<Student> result = studentService.getStudentById(999L);

        // Then
        assertThat(result).isEmpty();
    }

    @Test
    void testUpdateStudent_Success() {
        // Given
        Student updatedDetails = new Student("John Updated", "john.doe@test.edu", "+1-555-9999", "Engineering", 2021);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));
        when(studentRepository.save(any(Student.class))).thenReturn(student1);

        // When
        Student updated = studentService.updateStudent(1L, updatedDetails);

        // Then
        assertThat(updated).isNotNull();
        verify(studentRepository).save(student1);
        assertThat(student1.getName()).isEqualTo("John Updated");
    }

    @Test
    void testUpdateStudent_NotFound() {
        // Given
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> studentService.updateStudent(999L, student1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void testUpdateStudent_DuplicateEmail() {
        // Given
        Student updatedDetails = new Student("John Doe", "jane.smith@test.edu", "+1-555-0001", "Computer Science", 2021);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));
        when(studentRepository.findByEmail("jane.smith@test.edu")).thenReturn(Optional.of(student2));

        // When & Then
        assertThatThrownBy(() -> studentService.updateStudent(1L, updatedDetails))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already exists");
    }

    @Test
    void testDeleteStudent_Success() {
        // Given
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));

        // When
        studentService.deleteStudent(1L);

        // Then
        verify(studentRepository).delete(student1);
    }

    @Test
    void testDeleteStudent_NotFound() {
        // Given
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> studentService.deleteStudent(999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("not found");
    }

    @Test
    void testEnrollStudentInCourse_Success() {
        // Given
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course1));
        when(studentRepository.save(any(Student.class))).thenReturn(student1);

        // When
        Student enrolled = studentService.enrollStudentInCourse(1L, 1L);

        // Then
        assertThat(enrolled).isNotNull();
        assertThat(student1.getCourses()).contains(course1);
        verify(studentRepository).save(student1);
    }

    @Test
    void testEnrollStudentInCourse_StudentNotFound() {
        // Given
        when(studentRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> studentService.enrollStudentInCourse(999L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Student not found");
    }

    @Test
    void testEnrollStudentInCourse_CourseNotFound() {
        // Given
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));
        when(courseRepository.findById(999L)).thenReturn(Optional.empty());

        // When & Then
        assertThatThrownBy(() -> studentService.enrollStudentInCourse(1L, 999L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Course not found");
    }

    @Test
    void testEnrollStudentInCourse_AlreadyEnrolled() {
        // Given
        student1.addCourse(course1);
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student1));
        when(courseRepository.findById(1L)).thenReturn(Optional.of(course1));

        // When & Then
        assertThatThrownBy(() -> studentService.enrollStudentInCourse(1L, 1L))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already enrolled");
    }

    @Test
    void testGetStudentsByMajor() {
        // Given
        when(studentRepository.findByMajor("Computer Science")).thenReturn(Arrays.asList(student1));

        // When
        List<Student> result = studentService.getStudentsByMajor("Computer Science");

        // Then
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getMajor()).isEqualTo("Computer Science");
    }

    @Test
    void testGetStudentsWithCourses() {
        // Given
        when(studentRepository.findStudentsWithCourses()).thenReturn(Arrays.asList(student1));

        // When
        List<Student> result = studentService.getStudentsWithCourses();

        // Then
        assertThat(result).hasSize(1);
        verify(studentRepository).findStudentsWithCourses();
    }
}

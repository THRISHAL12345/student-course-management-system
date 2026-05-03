package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    @Autowired
    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Display list of all students (READ operation)
     */
    @GetMapping
    public String listStudents(Model model) {
        List<Student> students = studentService.getAllStudents();
        model.addAttribute("students", students);
        model.addAttribute("pageTitle", "All Students");
        return "students/list";
    }

    /**
     * Show form to create a new student (CREATE operation - form display)
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add New Student");
        return "students/form";
    }

    /**
     * Handle student creation form submission (CREATE operation - processing)
     */
    @PostMapping
    public String createStudent(@Valid @ModelAttribute("student") Student student,
                                BindingResult bindingResult,
                                RedirectAttributes redirectAttributes,
                                Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Student");
            return "students/form";
        }

        try {
            studentService.createStudent(student);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Student '" + student.getName() + "' created successfully!");
            return "redirect:/students";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Student");
            return "students/form";
        }
    }

    /**
     * Show form to edit a student (UPDATE operation - form display)
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Student student = studentService.getStudentById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
            model.addAttribute("student", student);
            model.addAttribute("pageTitle", "Edit Student");
            return "students/form";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/students";
        }
    }

    /**
     * Handle student update form submission (UPDATE operation - processing)
     */
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable Long id,
                               @Valid @ModelAttribute("student") Student student,
                               BindingResult bindingResult,
                               RedirectAttributes redirectAttributes,
                               Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Student");
            return "students/form";
        }

        try {
            studentService.updateStudent(id, student);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Student updated successfully!");
            return "redirect:/students";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Student");
            return "students/form";
        }
    }

    /**
     * Display student details with enrolled courses
     */
    @GetMapping("/view/{id}")
    public String viewStudent(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Student student = studentService.getStudentById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Student not found with id: " + id));
            List<Course> enrolledCourses = courseService.getCoursesByStudentId(id);
            List<Course> availableCourses = courseService.getAllCourses();
            
            model.addAttribute("student", student);
            model.addAttribute("enrolledCourses", enrolledCourses);
            model.addAttribute("availableCourses", availableCourses);
            model.addAttribute("pageTitle", "Student Details");
            return "students/view";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/students";
        }
    }

    /**
     * Enroll student in a course
     */
    @PostMapping("/{studentId}/enroll/{courseId}")
    public String enrollInCourse(@PathVariable Long studentId,
                                 @PathVariable Long courseId,
                                 RedirectAttributes redirectAttributes) {
        try {
            studentService.enrollStudentInCourse(studentId, courseId);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Student enrolled in course successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/students/view/" + studentId;
    }

    /**
     * Delete a student
     */
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            studentService.deleteStudent(id);
            redirectAttributes.addFlashAttribute("successMessage", "Student deleted successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/students";
    }

    /**
     * Display students with their courses (INNER JOIN demonstration)
     */
    @GetMapping("/with-courses")
    public String listStudentsWithCourses(Model model) {
        List<Object[]> studentCourseDetails = studentService.getStudentCourseDetails();
        model.addAttribute("studentCourseDetails", studentCourseDetails);
        model.addAttribute("pageTitle", "Students with Enrolled Courses");
        return "students/with-courses";
    }
}

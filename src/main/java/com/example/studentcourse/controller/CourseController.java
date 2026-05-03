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
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;
    private final StudentService studentService;

    @Autowired
    public CourseController(CourseService courseService, StudentService studentService) {
        this.courseService = courseService;
        this.studentService = studentService;
    }

    /**
     * Display list of all courses (READ operation)
     */
    @GetMapping
    public String listCourses(Model model) {
        List<Course> courses = courseService.getAllCourses();
        model.addAttribute("courses", courses);
        model.addAttribute("pageTitle", "All Courses");
        return "courses/list";
    }

    /**
     * Show form to create a new course (CREATE operation - form display)
     */
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("pageTitle", "Add New Course");
        return "courses/form";
    }

    /**
     * Handle course creation form submission (CREATE operation - processing)
     */
    @PostMapping
    public String createCourse(@Valid @ModelAttribute("course") Course course,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Course");
            return "courses/form";
        }

        try {
            courseService.createCourse(course);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Course '" + course.getCourseName() + "' created successfully!");
            return "redirect:/courses";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Add New Course");
            return "courses/form";
        }
    }

    /**
     * Show form to edit a course (UPDATE operation - form display)
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Course course = courseService.getCourseById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
            model.addAttribute("course", course);
            model.addAttribute("pageTitle", "Edit Course");
            return "courses/form";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/courses";
        }
    }

    /**
     * Handle course update form submission (UPDATE operation - processing)
     */
    @PostMapping("/update/{id}")
    public String updateCourse(@PathVariable Long id,
                              @Valid @ModelAttribute("course") Course course,
                              BindingResult bindingResult,
                              RedirectAttributes redirectAttributes,
                              Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Course");
            return "courses/form";
        }

        try {
            courseService.updateCourse(id, course);
            redirectAttributes.addFlashAttribute("successMessage", 
                "Course updated successfully!");
            return "redirect:/courses";
        } catch (IllegalArgumentException e) {
            model.addAttribute("errorMessage", e.getMessage());
            model.addAttribute("pageTitle", "Edit Course");
            return "courses/form";
        }
    }

    /**
     * Display course details with enrolled students
     */
    @GetMapping("/view/{id}")
    public String viewCourse(@PathVariable Long id, Model model, RedirectAttributes redirectAttributes) {
        try {
            Course course = courseService.getCourseById(id)
                    .orElseThrow(() -> new IllegalArgumentException("Course not found with id: " + id));
            List<Student> enrolledStudents = studentService.getStudentsByCourseId(id);
            
            model.addAttribute("course", course);
            model.addAttribute("enrolledStudents", enrolledStudents);
            model.addAttribute("pageTitle", "Course Details");
            return "courses/view";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/courses";
        }
    }

    /**
     * Delete a course
     */
    @GetMapping("/delete/{id}")
    public String deleteCourse(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            courseService.deleteCourse(id);
            redirectAttributes.addFlashAttribute("successMessage", "Course deleted successfully!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/courses";
    }
}

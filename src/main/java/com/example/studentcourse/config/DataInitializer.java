package com.example.studentcourse.config;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    @Autowired
    public DataInitializer(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Create sample students (10 students)
        Student student1 = new Student("John Smith", "john.smith@university.edu", "+1-555-0101", "Computer Science", 2021);
        Student student2 = new Student("Emily Johnson", "emily.johnson@university.edu", "+1-555-0102", "Computer Science", 2022);
        Student student3 = new Student("Michael Brown", "michael.brown@university.edu", "+1-555-0103", "Business Administration", 2020);
        Student student4 = new Student("Sarah Davis", "sarah.davis@university.edu", "+1-555-0104", "Mathematics", 2021);
        Student student5 = new Student("David Wilson", "david.wilson@university.edu", "+1-555-0105", "Engineering", 2022);
        Student student6 = new Student("Jessica Martinez", "jessica.martinez@university.edu", "+1-555-0106", "Psychology", 2023);
        Student student7 = new Student("James Anderson", "james.anderson@university.edu", "+1-555-0107", "Computer Science", 2021);
        Student student8 = new Student("Lisa Taylor", "lisa.taylor@university.edu", "+1-555-0108", "Biology", 2022);
        Student student9 = new Student("Robert Thomas", "robert.thomas@university.edu", "+1-555-0109", "Physics", 2020);
        Student student10 = new Student("Jennifer Moore", "jennifer.moore@university.edu", "+1-555-0110", "Chemistry", 2023);

        List<Student> students = Arrays.asList(student1, student2, student3, student4, student5, 
                                               student6, student7, student8, student9, student10);
        studentRepository.saveAll(students);

        // Create sample courses (10 courses)
        Course course1 = new Course("CS101", "Introduction to Programming", 
                "Learn the fundamentals of programming using Java", 3, "Dr. Alan Turing");
        Course course2 = new Course("CS201", "Data Structures and Algorithms", 
                "Advanced data structures and algorithmic techniques", 4, "Dr. Donald Knuth");
        Course course3 = new Course("MATH101", "Calculus I", 
                "Differential and integral calculus", 4, "Dr. Isaac Newton");
        Course course4 = new Course("BUS101", "Introduction to Business", 
                "Fundamentals of business management and economics", 3, "Prof. Peter Drucker");
        Course course5 = new Course("ENG201", "Software Engineering", 
                "Software development lifecycle and best practices", 3, "Dr. Frederick Brooks");
        Course course6 = new Course("PSY101", "Introduction to Psychology", 
                "Basic concepts and theories in psychology", 3, "Dr. Sigmund Freud");
        Course course7 = new Course("BIO101", "General Biology", 
                "Introduction to biological sciences", 4, "Dr. Charles Darwin");
        Course course8 = new Course("PHY101", "Physics I", 
                "Classical mechanics and thermodynamics", 4, "Dr. Albert Einstein");
        Course course9 = new Course("CHEM101", "General Chemistry", 
                "Fundamental principles of chemistry", 4, "Dr. Marie Curie");
        Course course10 = new Course("CS301", "Database Systems", 
                "Relational databases and SQL programming", 3, "Dr. Edgar Codd");

        List<Course> courses = Arrays.asList(course1, course2, course3, course4, course5, 
                                            course6, course7, course8, course9, course10);
        courseRepository.saveAll(courses);

        // Enroll students in courses to demonstrate relationships
        // Student 1 (John) - CS major
        student1.addCourse(course1);
        student1.addCourse(course2);
        student1.addCourse(course5);
        student1.addCourse(course10);

        // Student 2 (Emily) - CS major
        student2.addCourse(course1);
        student2.addCourse(course2);
        student2.addCourse(course3);

        // Student 3 (Michael) - Business major
        student3.addCourse(course4);
        student3.addCourse(course3);

        // Student 4 (Sarah) - Math major
        student4.addCourse(course3);
        student4.addCourse(course8);

        // Student 5 (David) - Engineering major
        student5.addCourse(course5);
        student5.addCourse(course8);
        student5.addCourse(course3);

        // Student 6 (Jessica) - Psychology major
        student6.addCourse(course6);
        student6.addCourse(course7);

        // Student 7 (James) - CS major
        student7.addCourse(course1);
        student7.addCourse(course10);
        student7.addCourse(course5);

        // Student 8 (Lisa) - Biology major
        student8.addCourse(course7);
        student8.addCourse(course9);

        // Student 9 (Robert) - Physics major
        student9.addCourse(course8);
        student9.addCourse(course3);
        student9.addCourse(course9);

        // Student 10 (Jennifer) - Chemistry major
        student10.addCourse(course9);
        student10.addCourse(course7);

        // Save all students with their course enrollments
        studentRepository.saveAll(students);

        System.out.println("========================================");
        System.out.println("Database initialized with sample data!");
        System.out.println("Students: " + studentRepository.count());
        System.out.println("Courses: " + courseRepository.count());
        System.out.println("========================================");
    }
}

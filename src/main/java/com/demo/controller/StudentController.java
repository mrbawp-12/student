package com.demo.controller;

import com.demo.model.Student;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {
    private final List<Student> students = new ArrayList<>();

    public StudentController() {
        students.add(new Student(1, "Nguyen Van A", 8.5));
        students.add(new Student(2, "Le Van B", 7.0));
        students.add(new Student(3, "Pham Ngoc Duc", 9.0));
        students.add(new Student(4, "Pham Thi Dung", 6.5));
        students.add(new Student(5, "Toi va Em", 8.0));
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/students";
    }

    @GetMapping("/students")
    public String showStudents(Model model) {
        model.addAttribute("students", students);
        return "student";
    }

    @GetMapping("/add-student")
    public String showAddStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    @PostMapping("/add-student")
    public String addStudent(@ModelAttribute Student student) {
        students.add(student);
        return "redirect:/students";
    }
}
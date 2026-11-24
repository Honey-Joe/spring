
package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.model.Student;
import com.example.service.StudentService;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Display all students
    @GetMapping
    public String listStudents(Model model) {

        model.addAttribute(
                "students",
                service.getAllStudents()
        );

        return "students";
    }

    // Show add form
    @GetMapping("/add")
    public String showAddForm(Model model) {

        model.addAttribute("student", new Student());

        return "add-student";
    }

    // Save student
    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute("student") Student student) {

        service.addStudent(student);

        return "redirect:/students";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String showEditForm(
            @PathVariable int id,
            Model model) {

        Student student = service.getStudentById(id);

        if (student == null) {
            return "redirect:/students";
        }

        model.addAttribute("student", student);

        return "edit-student";
    }

    // Update student
    @PostMapping("/update")
    public String updateStudent(
            @ModelAttribute("student") Student student) {

        service.updateStudent(student);

        return "redirect:/students";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {

        service.deleteStudent(id);

        return "redirect:/students";
    }
}

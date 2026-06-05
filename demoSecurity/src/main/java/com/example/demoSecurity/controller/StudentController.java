package com.example.demoSecurity.controller;

import com.example.demoSecurity.model.Student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class StudentController {

    List<Student> l = new ArrayList<>(Arrays.asList(
            new Student(1, "john", "java"),
            new Student(2, "july", "sb")
    ));

    @GetMapping("students")
    public List<Student> getStudents() {
        return l;
    }

    @PostMapping("students")
    public String addStudent(@RequestBody Student std) {
        l.add(std);
        return "added";
    }

    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }
}
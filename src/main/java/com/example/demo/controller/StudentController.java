package com.example.demo.controller;

import com.example.demo.exception.BadRequestException;
import com.example.demo.model.Student;
import com.example.demo.service.StudentService;
import com.example.demo.validator.StudentValidator;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping("/students")
    public ResponseEntity<?> createStudents(@RequestBody List<Student> students) {

        try {
            StudentValidator.validate(students);

            List<Student> saved = studentService.addStudents(students);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(saved);

        } catch (BadRequestException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erreur serveur");
        }
    }
}

package com.example.demo.validator;

import com.example.demo.exception.BadRequestException;
import com.example.demo.model.Student;

import java.util.List;

public class StudentValidator {

    public static void validate(List<Student> students) {

        for (Student student : students) {

            if (student.getReference() == null || student.getReference().isBlank()) {
                throw new BadRequestException("Student.reference cannot be null");
            }

            if (student.getFirstName() == null || student.getFirstName().isBlank()) {
                throw new BadRequestException("Student.firstName cannot be null");
            }

            if (student.getLastName() == null || student.getLastName().isBlank()) {
                throw new BadRequestException("Student.lastName cannot be null");
            }
        }
    }
}
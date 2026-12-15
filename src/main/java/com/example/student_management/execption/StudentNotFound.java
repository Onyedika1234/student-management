package com.example.student_management.execption;

public class StudentNotFound extends RuntimeException {
    public StudentNotFound(Integer id) {
        super("Student with id " + id + " not found");
    }
}

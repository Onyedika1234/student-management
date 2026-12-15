package com.example.student_management.execption;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@ControllerAdvice

public class GeneralException extends RuntimeException {
    @ExceptionHandler(StudentNotFound.class)

    public ResponseEntity<Map<String, Object>> handleStudentNotFoundException(StudentNotFound ex, WebRequest request) {
        Map<String, Object> errBody = new HashMap<>();

        errBody.put("status: ", HttpStatus.NOT_FOUND);
        errBody.put("message: ", "Student not found");
        errBody.put("timeStamp: ", LocalDateTime.now());

        return new ResponseEntity<>(errBody, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(GeneralException.class)

    public ResponseEntity<Map<String, Object>> handleGlobalException(GeneralException ex, WebRequest request) {
        Map<String, Object> generalExp = new HashMap<>();

        generalExp.put("status: ", HttpStatus.INTERNAL_SERVER_ERROR);
        generalExp.put("message: ", "Internal Server Error");
        generalExp.put("timeStamp: ", LocalDateTime.now());

        return new ResponseEntity<>(generalExp, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}

package com.example.student_management.services;

import com.example.student_management.entities.Student;
import com.example.student_management.execption.StudentNotFound;
import com.example.student_management.repositories.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;

@Service
@Transactional
public class StudentService {
    private final StudentRepository studentRepository;

    StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public ArrayList<Student> getStudents() {
        return (ArrayList<Student>) studentRepository.findAll();
    }

    public ResponseEntity<String> addStudent(@RequestBody Student student) {
        if(studentRepository.existsByEmail(student.getEmail())) {
            return ResponseEntity.status(400).body("Student with this email already exist");
        }
        if(studentRepository.findAll().isEmpty()) {
            student.setId(1);
        } else {
            student.setId(studentRepository.findAll().size() + 1);
        }

        Student savedStudent = studentRepository.save(student);

        return ResponseEntity.status(201).body("Student added Successfully!!!");
    }

    public ResponseEntity<Student> getStudent(@PathVariable Integer id) {
        return studentRepository.findById(id). map(ResponseEntity::ok).orElseThrow(() -> new StudentNotFound(id));
    }

    public Student updateStudent(@PathVariable Integer id, @RequestBody Student student) {
        Student s = studentRepository.findById(id).orElseThrow(() -> new StudentNotFound(id));

        s.setEmail(student.getEmail());
        s.setName(student.getName());
        return studentRepository.save(s);
    }

    public void deleteStudent(@PathVariable Integer id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFound(id));
        studentRepository.delete(student);
    }
}

package com.example.student_management.controllers;

import com.example.student_management.entities.User;
import com.example.student_management.repositories.UserRepository;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class Auth {

    private final UserRepository userRepository;

    public Auth(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/signup")
    public ResponseEntity<String> signUp(@RequestBody User user) {

        if(user.getName().isEmpty() || user.getEmail().isEmpty() || user.getPassword().isEmpty()){
            return ResponseEntity.status(HttpStatus.CREATED).body("All fields should be filled");
        }

        boolean emailExist = userRepository.existsByEmail(user.getEmail());
        if(emailExist) {
            return ResponseEntity.status(400).body("Email already Exists");
        }

        User savedUser = userRepository.save(user);

        return ResponseEntity.status(201).body("User created successfully");
    }
    
    @GetMapping("/users")
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
}

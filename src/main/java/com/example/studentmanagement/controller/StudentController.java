package com.example.studentmanagement.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentmanagement.model.User;
import com.example.studentmanagement.repository.UserRepository;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final UserRepository repository;

    public StudentController(UserRepository repository) {
        this.repository = repository;
    }

    // CREATE
    @PostMapping
    public User createStudent(@RequestBody User student) {
        return repository.save(student);
    }

    // READ ALL
    @GetMapping
    public List<User> getAllStudents() {
        return repository.findAll();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getStudentById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateStudent(
            @PathVariable Long id,
            @RequestBody User student) {

        User dbStudent = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        dbStudent.setUsername(student.getUsername());
        dbStudent.setPassword(student.getPassword());

        return repository.save(dbStudent);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        repository.deleteById(id);
        return "User deleted successfully";
    }
}

package com.example.student_consumer.controller;

import com.example.student_consumer.dto.Student;
import com.example.student_consumer.service.StudentConsumerServiceUsingRestclient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consumer-restclient")
public class StudentConsumerControllerUsingRestClient {

    private final StudentConsumerServiceUsingRestclient studentConsumerService;

    public StudentConsumerControllerUsingRestClient(
            StudentConsumerServiceUsingRestclient studentConsumerService) {
        this.studentConsumerService = studentConsumerService;
    }

    // 1. Save Student - POST
    @PostMapping("/save")
    public ResponseEntity<String> saveStudent(
            @RequestBody Student student) {

        return studentConsumerService.saveStudent(student);
    }

    // 2. Update Student - PUT
    @PutMapping("/update")
    public ResponseEntity<String> updateStudent(
            @RequestParam String studentEmail,
            @RequestBody Student student) {

        return studentConsumerService.updateStudent(
                studentEmail, student);
    }

    // 3. Get All Students - GET
    @GetMapping("/all")
    public ResponseEntity<String> getAllStudents() {

        return studentConsumerService.getAllStudents();
    }

    // 4. Get Student By ID - GET
    @GetMapping("/get/{studentId}")
    public ResponseEntity<String> getStudentById(
            @PathVariable Long studentId) {

        return studentConsumerService.getStudentById(studentId);
    }

    // 5. Delete Student - DELETE
    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Long studentId) {

        return studentConsumerService.deleteStudent(studentId);
    }
}


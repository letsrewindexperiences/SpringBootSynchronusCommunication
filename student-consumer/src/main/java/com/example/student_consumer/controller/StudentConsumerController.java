package com.example.student_consumer.controller;

import com.example.student_consumer.dto.Student;
import com.example.student_consumer.service.StudentConsumerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consumer")
public class StudentConsumerController {

    @Autowired
    private StudentConsumerService studentConsumerService;

    // 1. Save Student - POST
    @PostMapping("/save")
    public ResponseEntity<Student> saveStudent(
            @RequestBody Student student) {

        Student savedStudent =
                studentConsumerService.saveStudent(student);

        return ResponseEntity.ok(savedStudent);
    }

    // 2. Update Student - PUT
    @PutMapping("/update")
    public ResponseEntity<String> updateStudent(
            @RequestParam String studentEmail,
            @RequestBody Student student) {

        String response =
                studentConsumerService.updateStudent(
                        studentEmail,
                        student
                );

        return ResponseEntity.ok(response);
    }

    // 3. Get All Students - GET
    @GetMapping("/all")
    public ResponseEntity<String> getAllStudents() {

        String response =
                studentConsumerService.getAllStudents();

        return ResponseEntity.ok(response);
    }

    // 4. Get Student By ID - GET
    @GetMapping("/get/{studentId}")
    public ResponseEntity<String> getStudentById(
            @PathVariable Long studentId) {

        String response =
                studentConsumerService.getStudentById(studentId);

        return ResponseEntity.ok(response);
    }

    // 5. Delete Student - DELETE
    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<String> deleteStudent(
            @PathVariable Long studentId) {

        String response =
                studentConsumerService.deleteStudent(studentId);

        return ResponseEntity.ok(response);
    }
}


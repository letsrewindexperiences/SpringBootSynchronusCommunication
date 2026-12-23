package com.example.student_service_jpa.controller;

import com.example.student_service_jpa.model.Student;
import com.example.student_service_jpa.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //Create a new student
    @PostMapping("/save")
    public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
        Student savedStudent = studentService.saveStudent(student);
        return ResponseEntity.ok(savedStudent);
    }

    //update a student
    @PutMapping("/update")
    public ResponseEntity<Student> updateStudent(@RequestParam String studentEmail, @RequestBody Student student) {
        Student updatedStudent = null;
        updatedStudent = studentService.updateStudent(studentEmail, student);
        return ResponseEntity.ok(updatedStudent);
    }

    // get all students
    @GetMapping("/all")
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(studentService.getAllStudents());
    }

    //delete a student
    @DeleteMapping("/delete/{studentId}")
    public ResponseEntity<Student> deleteStudent(@PathVariable Long studentId) {
        Student deletedStudent = studentService.deleteStudent(studentId);
        return ResponseEntity.ok(deletedStudent);
    }

    // get a student by id
    @GetMapping("/get/{studentId}")
    public ResponseEntity<Student> getStudentInfo(@PathVariable Long studentId) throws Exception {
        Student studentInfo = studentService.getStudentInfo(studentId);
        if (studentInfo != null) {
            return ResponseEntity.ok(studentInfo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

}

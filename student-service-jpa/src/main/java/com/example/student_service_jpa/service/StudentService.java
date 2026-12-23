package com.example.student_service_jpa.service;


import com.example.student_service_jpa.model.Student;

import java.util.List;

public interface StudentService {

    Student getStudentInfo(Long studentId) throws Exception;
    Student saveStudent(Student student);
    Student updateStudent(String email, Student student);
    Student deleteStudent(Long studentId);
    List<Student> getAllStudents();
}

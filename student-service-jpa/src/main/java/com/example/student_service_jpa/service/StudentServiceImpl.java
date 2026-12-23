package com.example.student_service_jpa.service;

import com.example.student_service_jpa.exception.UserDetailsAlreadyExist;
import com.example.student_service_jpa.exception.UserDetailsNotPresent;
import com.example.student_service_jpa.model.Student;
import com.example.student_service_jpa.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Student getStudentInfo(Long studentId) {
        return studentRepository.getReferenceById(studentId);
    }

    @Override
    public Student saveStudent(Student student) {
        studentRepository.findByStudentEmail(student.getStudentEmail()).ifPresent(existingStudent -> {
            throw new UserDetailsAlreadyExist("Student with email " + student.getStudentEmail() + " already exists.");
        });
        return studentRepository.save(student);
    }

    @Override
    public Student updateStudent(String email, Student student) {
        Student dbStudent = studentRepository.findByStudentEmail(email)
                .orElseThrow(() -> new UserDetailsNotPresent("Student not found with email: " + email)); // Ensure the student exists before updating
        dbStudent.setStudentName(student.getStudentName());
        dbStudent.setStudentEmail(student.getStudentEmail());
        dbStudent.setStudentPhone(student.getStudentPhone());
        dbStudent.setStudentAddress(student.getStudentAddress());

        return studentRepository.save(dbStudent);
    }

    @Override
    public Student deleteStudent(Long studentId) {
        Student student = studentRepository.getReferenceById(studentId);
        studentRepository.deleteById(studentId);
        return student;
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }
}

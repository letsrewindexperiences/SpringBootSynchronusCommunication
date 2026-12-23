package com.example.student_consumer.service;

import com.example.student_consumer.dto.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class StudentConsumerServiceUsingRestclient {

    private final RestClient restClient;

    public StudentConsumerServiceUsingRestclient(RestClient restClient) {
        this.restClient = restClient;
    }

    // 1. Save Student - POST
    public ResponseEntity<String> saveStudent(Student student) {

        return restClient.post()
                .uri("/save")
                .body(student)
                .retrieve()
                .toEntity(String.class);
    }

    // 2. Update Student - PUT
    public ResponseEntity<String> updateStudent(
            String studentEmail, Student student) {

        return restClient.put()
                .uri(uriBuilder -> uriBuilder
                        .path("/update")
                        .queryParam("studentEmail", studentEmail)
                        .build())
                .body(student)
                .retrieve()
                .toEntity(String.class);
    }

    // 3. Get All Students - GET
    public ResponseEntity<String> getAllStudents() {

        return restClient.get()
                .uri("/all")
                .retrieve()
                .toEntity(String.class);
    }

    // 4. Get Student By ID - GET
    public ResponseEntity<String> getStudentById(Long studentId) {

        return restClient.get()
                .uri("/get/{studentId}", studentId)
                .retrieve()
                .toEntity(String.class);
    }

    // 5. Delete Student - DELETE
    public ResponseEntity<String> deleteStudent(Long studentId) {

        return restClient.delete()
                .uri("/delete/{studentId}", studentId)
                .retrieve()
                .toEntity(String.class);
    }
}


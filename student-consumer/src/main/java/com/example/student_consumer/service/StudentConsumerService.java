package com.example.student_consumer.service;

import com.example.student_consumer.dto.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class StudentConsumerService {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${student.service.base-url}")
    private String studentServiceUrl;

    // 1. Save Student - POST
    public Student saveStudent(Student student) {

        String url = studentServiceUrl + "/save";

        ResponseEntity<Student> response =
                restTemplate.postForEntity(
                        url,
                        student,
                        Student.class
                );

        return response.getBody();
    }

    // 2. Update Student - PUT
    public String updateStudent(String studentEmail, Student student) {

        String url = studentServiceUrl
                + "/update?studentEmail=" + studentEmail;

        HttpEntity<Student> requestEntity =
                new HttpEntity<>(student);

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.PUT,
                        requestEntity,
                        String.class
                );

        return response.getBody();
    }

    // 3. Get All Students - GET
    public String getAllStudents() {

        String url = studentServiceUrl + "/all";

        ResponseEntity<String> response =
                restTemplate.getForEntity(
                        url,
                        String.class
                );

        return response.getBody();
    }

    // 4. Get Student By ID - GET
    public String getStudentById(Long studentId) {

        String url = studentServiceUrl
                + "/get/" + studentId;

        try {
            ResponseEntity<String> response =
                    restTemplate.getForEntity(
                            url,
                            String.class
                    );

            return response.getBody();

        } catch (HttpClientErrorException ex) {
            return ex.getResponseBodyAsString();
        }
    }

    // 5. Delete Student - DELETE
    public String deleteStudent(Long studentId) {

        String url = studentServiceUrl
                + "/delete/" + studentId;

        ResponseEntity<String> response =
                restTemplate.exchange(
                        url,
                        HttpMethod.DELETE,
                        null,
                        String.class
                );

        return response.getBody();
    }
}


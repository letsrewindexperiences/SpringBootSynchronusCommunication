package com.example.student_service_jpa.exception;

public class UserDetailsNotPresent extends RuntimeException {
    public UserDetailsNotPresent() {
        super();
    }

    public UserDetailsNotPresent(String message) {
        super(message);
    }
}

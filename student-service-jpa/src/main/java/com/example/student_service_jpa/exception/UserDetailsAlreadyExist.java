package com.example.student_service_jpa.exception;

public class UserDetailsAlreadyExist extends RuntimeException {

    public UserDetailsAlreadyExist(){
        super();
    }

    public UserDetailsAlreadyExist(String message) {
        super(message);
    }
}

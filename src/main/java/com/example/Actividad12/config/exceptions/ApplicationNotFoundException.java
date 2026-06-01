package com.example.Actividad12.config.exceptions;

import org.springframework.http.HttpStatus;

public class ApplicationNotFoundException extends CustomException {

    public ApplicationNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}
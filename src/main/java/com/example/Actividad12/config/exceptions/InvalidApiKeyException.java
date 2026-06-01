package com.example.Actividad12.config.exceptions;

import org.springframework.http.HttpStatus;

public class InvalidApiKeyException extends CustomException {

    public InvalidApiKeyException(String message) {
        super(message, HttpStatus.UNAUTHORIZED);
    }
}
package com.roadtosenior.taskmanager.core.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends  AppException{

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " with id " + id + " not found", HttpStatus.NOT_FOUND);
    }

    public ResourceNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }


}

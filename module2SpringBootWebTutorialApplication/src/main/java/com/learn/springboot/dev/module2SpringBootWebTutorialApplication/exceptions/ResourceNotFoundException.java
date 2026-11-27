package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.exceptions;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String message) {
        super(message);
    }
}

package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.advices;

import com.learn.springboot.dev.module2SpringBootWebTutorialApplication.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalExceptionHandler {//all the controllers exceptions are registered here using @RestControllerAdvice
//    @ExceptionHandler(NoSuchElementException.class)//define which kind of exception do u want to handle
//    public ResponseEntity<ApiError> handleResourceNotFound(NoSuchElementException exception){//here get the object of this NoSuchElementException
////        return ResponseEntity
////                .status(HttpStatus.NOT_FOUND)
////                .body(exception.getMessage());
//
//        ApiError apiError = ApiError.builder().status(HttpStatus.NOT_FOUND).message("Resource not found").build();
//        return new ResponseEntity<>(apiError, HttpStatus. NOT_FOUND);


        @ExceptionHandler(ResourceNotFoundException.class)
        public ResponseEntity<ApiError> handleResourceNotFound(ResourceNotFoundException exception){
          ApiError apiError = ApiError.builder()
                  .status(HttpStatus.NOT_FOUND)
                  .message(exception.getMessage())//get the message from any controller
                  .build();//to v
          return new ResponseEntity<>(apiError, HttpStatus. NOT_FOUND);

                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     }

    }

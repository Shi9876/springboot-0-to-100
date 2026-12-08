package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.advices;

import com.learn.springboot.dev.module2SpringBootWebTutorialApplication.exceptions.ResourceNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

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
        public ResponseEntity<ApiResponse<?>> handleResourceNotFound(ResourceNotFoundException exception){//now entities are not returning an ApiError instead they are returning the ApiResponse
          ApiError apiError = ApiError.builder()//created api builder
                  .status(HttpStatus.NOT_FOUND)
                  .message(exception.getMessage())//get the message from any controller
                  .build();//to v
          //return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
            return buildErrorResponseEntity(apiError);
        }

    @ExceptionHandler(Exception.class)//Parent of all the exceptions
        public ResponseEntity<ApiResponse<?>> handleInternalServerError(Exception exception){
            ApiError apiError = ApiError.builder()
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .message(exception.getMessage())
                    .build();
           // return new ResponseEntity<>(apiError, HttpStatus.INTERNAL_SERVER_ERROR);
             return buildErrorResponseEntity(apiError);
        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<ApiResponse<?>> handleInputValidationErrors(MethodArgumentNotValidException exception){
          List<String> errors =  exception
                    .getBindingResult()//combines all the exceptions and bind them into one little exception
                    .getAllErrors()//will give a list of all the errors
                    .stream()//stream inside each of the error
                    .map(error -> error.getDefaultMessage())//map all the errors (got default messages from all the errors)
                    .collect(Collectors.toList());//collect them as a single list of string

            ApiError apiError = ApiError.builder()
                    .status(HttpStatus.BAD_REQUEST)//not passing the valid inputs that's why it is bad request
//                   .message(errors.toString())//will get single string
                    .message("Input Validation failed")//Now will get a list of errors instead of just a single string
                    .subErrors(errors)
                    .build();
            //return new ResponseEntity<>(apiError, HttpStatus.BAD_REQUEST);
            return buildErrorResponseEntity(apiError);
        }

        private ResponseEntity<ApiResponse<?>> buildErrorResponseEntity(ApiError apiError) {
        return new ResponseEntity<>(new ApiResponse<>(apiError), apiError.getStatus());//internal method
            //from the ApiResponse they are actually returning the error
    }
}


//Note: All the internal method we should write at below and all the external at the top
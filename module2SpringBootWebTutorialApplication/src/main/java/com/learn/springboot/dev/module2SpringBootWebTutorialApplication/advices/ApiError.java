package com.learn.springboot.dev.module2SpringBootWebTutorialApplication.advices;

import lombok.Builder;
import lombok.Data;
import org.springframework.http.HttpStatus;

import java.util.List;

@Data
@Builder
public class ApiError {
    private HttpStatus status;
    private String message;

    //to make the errors more concise - changing the format for this ApiError
    private List<String> subErrors;
}

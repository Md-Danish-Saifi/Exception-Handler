package com.exception.handler.exceptions;

import com.exception.handler.model.ApiError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@ControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(NoProductFoundExceptions.class)
    public ResponseEntity<ApiError> handleNoProductFound(){
        ApiError er = new ApiError(400,"Product Not Found",new Date());
        return new ResponseEntity<>(er,HttpStatus.BAD_REQUEST);
    }

}

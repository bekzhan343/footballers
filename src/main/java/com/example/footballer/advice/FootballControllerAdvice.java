package com.example.footballer.advice;

import com.example.footballer.exceptions.DataExistsException;
import com.example.footballer.exceptions.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class FootballControllerAdvice {

    @ExceptionHandler
    @ResponseBody
    public ResponseEntity<String> handlerNotFoundException(NotFoundException exception){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getLocalizedMessage());
    }

    @ExceptionHandler
    @ResponseBody
    public ResponseEntity<String> handlerDataExistsException(DataExistsException exception){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(exception.getLocalizedMessage());
    }
}

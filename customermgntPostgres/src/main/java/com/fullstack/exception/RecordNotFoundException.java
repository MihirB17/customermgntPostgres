package com.fullstack.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


public class RecordNotFoundException extends RuntimeException{

    public RecordNotFoundException(String msg){
        super(msg);
    }

}

package com.aadarsh.loans.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.CONTENT_TOO_LARGE)
public class LoansAlreadyExistException extends RuntimeException {

    public  LoansAlreadyExistException(String ex){
        super(ex);
    }
}

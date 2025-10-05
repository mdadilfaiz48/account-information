package com.example.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;


public class AccountException extends Exception{
     private String code;
     private String massage;

    public AccountException(String code, String massage) {
        this.code = code;
        this.massage = massage;
    }

    public String getCode() {
        return code;
    }

    public String getMassage() {
        return massage;
    }
}

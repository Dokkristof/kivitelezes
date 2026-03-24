package com.example;

public class InsufficientFundsException extends RuntimeException {
    public InsufficientFundsException(String msg){
        super(msg);
    }
}
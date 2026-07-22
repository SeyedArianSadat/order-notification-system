package com.arian.orderservice.exception;

public class BusinessException extends RuntimeException {
    public BusinessException(String error, String message) {
        super(message);
    }
}

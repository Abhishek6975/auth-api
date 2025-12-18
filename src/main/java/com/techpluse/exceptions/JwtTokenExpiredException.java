package com.techpluse.exceptions;

public class JwtTokenExpiredException extends RuntimeException{
    public JwtTokenExpiredException(String message) {
        super(message);
    }
}

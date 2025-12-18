package com.techpluse.controller;

import com.techpluse.exceptions.ExistDataException;
import com.techpluse.exceptions.InvalidInputException;
import com.techpluse.exceptions.ResourceNotFoundException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/test")
public class ExceptionTestController {

    @GetMapping("/unauthorized")
    void unauthorized() {
        throw new BadCredentialsException("Invalid credentials");
    }

    @GetMapping("/disabled")
    void disabled() {
        throw new DisabledException("User is disabled");
    }

    @GetMapping("/not-found")
    void notFound() {
        throw new ResourceNotFoundException("Resource not found");
    }

    @GetMapping("/illegal")
    void illegal() {
        throw new IllegalArgumentException("Invalid argument");
    }

    @GetMapping("/invalid-input")
    void invalidInput() {
        throw new InvalidInputException("Invalid input provided");
    }

    @GetMapping("/exist")
    void exist() {
        throw new ExistDataException("Data already exists");
    }

    @GetMapping("/global")
    void global() {
        throw new RuntimeException("Boom");
    }
}

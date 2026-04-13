package com.nnenna.signupendpoint.controller;

import com.nnenna.signupendpoint.exception.SignupValidationException;
import com.nnenna.signupendpoint.payload.SignupRequest;
import com.nnenna.signupendpoint.payload.SignupResponse;
import com.nnenna.signupendpoint.service.SignupService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/signup")
public class SignupController {

    private final SignupService signupService;

    public SignupController(SignupService signupService) {
        this.signupService = signupService;
    }

    @PostMapping
    public SignupResponse signup(@RequestBody SignupRequest signupRequest) {
        return signupService.signup(signupRequest);
    }

    @org.springframework.web.bind.annotation.ExceptionHandler(SignupValidationException.class)
    @org.springframework.web.bind.annotation.ResponseStatus(HttpStatus.BAD_REQUEST)
    public SignupResponse handleValidationException(SignupValidationException exception) {
        return new SignupResponse(exception.getMessage());
    }
}

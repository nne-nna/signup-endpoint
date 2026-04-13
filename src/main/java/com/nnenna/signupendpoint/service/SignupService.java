package com.nnenna.signupendpoint.service;

import com.nnenna.signupendpoint.exception.SignupValidationException;
import com.nnenna.signupendpoint.model.Signup;
import com.nnenna.signupendpoint.payload.SignupRequest;
import com.nnenna.signupendpoint.payload.SignupResponse;
import org.springframework.stereotype.Service;

@Service
public class SignupService {

    public SignupResponse signup(SignupRequest signupRequest) {
        if (signupRequest.getEmail() == null || signupRequest.getEmail().isBlank()) {
            throw new SignupValidationException("Email is required");
        }

        Signup signup = new Signup(
                signupRequest.getFirstname(),
                signupRequest.getLastname(),
                signupRequest.getEmail()
        );

        return new SignupResponse(signup.message());
    }
}

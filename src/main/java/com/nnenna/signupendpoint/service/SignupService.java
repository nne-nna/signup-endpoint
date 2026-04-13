package com.nnenna.signupendpoint.service;

import com.nnenna.signupendpoint.exception.SignupValidationException;
import com.nnenna.signupendpoint.model.Signup;
import com.nnenna.signupendpoint.payload.SignupRequest;
import com.nnenna.signupendpoint.payload.SignupResponse;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class SignupService {

    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    public SignupResponse signup(SignupRequest signupRequest) {
        if (signupRequest.getEmail() == null || signupRequest.getEmail().isBlank()) {
            throw new SignupValidationException("Email is required");
        }

        if (!EMAIL_PATTERN.matcher(signupRequest.getEmail()).matches()) {
            throw new SignupValidationException("Email format is invalid");
        }

        Signup signup = new Signup(
                signupRequest.getFirstname(),
                signupRequest.getLastname(),
                signupRequest.getEmail()
        );

        return new SignupResponse(signup.message());
    }
}

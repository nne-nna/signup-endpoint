package com.nnenna.signupendpoint.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Signup {

    private String firstname;
    private String lastname;
    private String email;

    public String message() {
        return "Dear %s %s, thank you for signing up with %s".formatted(firstname, lastname, email);
    }
}

package com.nnenna.signupendpoint;

import com.nnenna.signupendpoint.controller.SignupController;
import com.nnenna.signupendpoint.service.SignupService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
class SignupEndpointApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    void signupReturnsThankYouMessage() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new SignupController(new SignupService())).build();

        mockMvc.perform(post("/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {
                                  "firstname": "Joy",
                                  "lastname": "Usman",
                                  "email": "joyusman@gmail.com"
                                }
                                """))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("""
                        {
                          "message": "Dear Joy Usman, thank you for signing up with joyusman@gmail.com"
                        }
                        """));
    }

    @Test
    void signupReturnsErrorWhenEmailIsEmpty() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new SignupController(new SignupService())).build();

        mockMvc.perform(post("/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                .content("""
                                {
                                  "firstname": "Joy",
                                  "lastname": "Usman",
                                  "email": ""
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("""
                        {
                          "message": "Email is required"
                        }
                        """));
    }

    @Test
    void signupReturnsErrorWhenEmailFormatIsInvalid() throws Exception {
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(new SignupController(new SignupService())).build();

        mockMvc.perform(post("/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {
                                  "firstname": "Joy",
                                  "lastname": "Usman",
                                  "email": "joyusman"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("""
                        {
                          "message": "Email format is invalid"
                        }
                        """));
    }
}

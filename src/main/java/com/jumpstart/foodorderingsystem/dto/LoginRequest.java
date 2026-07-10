package com.jumpstart.foodorderingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/*
 * This class stores the information
 * entered by the user when logging in.
 *
 * The client sends:
 *
 * email
 * password
 */
public class LoginRequest {

    /*
     * User email.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email")
    private String email;

    /*
     * User password.
     */
    @NotBlank(message = "Password is required")
    private String password;

    public LoginRequest() {
    }

    public LoginRequest(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
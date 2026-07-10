package com.jumpstart.foodorderingsystem.dto;

/*
 * This class is returned to Postman after a user
 * registers successfully.
 *
 * Notice:
 * the password is never returned.
 */
public class RegisterResponse {

    private String message;

    public RegisterResponse() {
    }

    public RegisterResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
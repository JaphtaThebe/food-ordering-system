package com.jumpstart.foodorderingsystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/*
 * This class receives data sent from Postman.
 *
 * Example:
 *
 * {
 *   "name":"Japhta",
 *   "email":"abc@gmail.com",
 *   "password":"123456",
 *   "phoneNumber":"0712345678",
 *   "address":"Pretoria"
 * }
 */
public class RegisterRequest {

    /*
     * User's full name.
     */
    @NotBlank(message = "Name is required")
    private String name;

    /*
     * Email must be valid.
     */
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    /*
     * Password must be at least 6 characters.
     */
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;

    /*
     * Phone number is required.
     */
    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    /*
     * Address is optional.
     */
    private String address;

    public RegisterRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
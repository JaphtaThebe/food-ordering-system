package com.jumpstart.foodorderingsystem.dto;

import java.util.List;

/*
 * This object is returned after
 * a successful login.
 *
 * The client will receive:
 *
 * JWT Token
 * Email
 * Name
 * Roles
 */
public class LoginResponse {

    /*
     * JWT token.
     */
    private String token;

    /*
     * User email.
     */
    private String email;

    /*
     * User name.
     */
    private String name;

    /*
     * User roles.
     *
     * Example
     *
     * ADMIN
     *
     * or
     *
     * CUSTOMER
     */
    private List<String> roles;

    public LoginResponse() {
    }

    public LoginResponse(
            String token,
            String email,
            String name,
            List<String> roles) {

        this.token = token;
        this.email = email;
        this.name = name;
        this.roles = roles;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}
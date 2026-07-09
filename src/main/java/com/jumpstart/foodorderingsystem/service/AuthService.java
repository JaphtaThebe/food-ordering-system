package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.LoginRequest;
import com.jumpstart.foodorderingsystem.dto.LoginResponse;
import com.jumpstart.foodorderingsystem.dto.RegisterRequest;
import com.jumpstart.foodorderingsystem.response.Response;

public interface AuthService {

    /*
     * Registers a new user.
     */
    Response<String> register(RegisterRequest request);

    /*
     * Login a user.
     */
    Response<LoginResponse> login(LoginRequest request);
}
package com.jumpstart.foodorderingsystem.controller;

import com.jumpstart.foodorderingsystem.dto.RegisterRequest;
import com.jumpstart.foodorderingsystem.response.Response;
import com.jumpstart.foodorderingsystem.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.jumpstart.foodorderingsystem.dto.LoginRequest;
import com.jumpstart.foodorderingsystem.dto.LoginResponse;

/*
 * Handles all authentication requests.
 *
 * Right now it only supports registration.
 */

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {

        this.authService = authService;
    }
    /*
     * ==========================================
     * REGISTER USER
     * ==========================================
     *
     * POST
     *
     * http://localhost:8085/api/auth/register
     *
     * This endpoint creates a new CUSTOMER account.
     */
    @PostMapping("/register")
    public ResponseEntity<Response<String>> register(

            @RequestBody
            @Valid
            RegisterRequest request) {

        return ResponseEntity.ok(

                authService.register(request)
        );
    }
    /*
     * ========================================
     * LOGIN
     * ========================================
     *
     * POST
     *
     * /api/auth/login
     *
     * Returns a JWT token.
     */
    @PostMapping("/login")
    public Response<LoginResponse> login(

            @Valid

            @RequestBody

            LoginRequest request

    ) {

        return authService.login(request);

    }


}
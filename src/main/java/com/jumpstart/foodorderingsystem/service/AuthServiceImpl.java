package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.RegisterRequest;
import com.jumpstart.foodorderingsystem.entity.Role;
import com.jumpstart.foodorderingsystem.entity.User;
import com.jumpstart.foodorderingsystem.repository.RoleRepository;
import com.jumpstart.foodorderingsystem.repository.UserRepository;
import com.jumpstart.foodorderingsystem.response.Response;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.jumpstart.foodorderingsystem.dto.LoginRequest;
import com.jumpstart.foodorderingsystem.dto.LoginResponse;

import com.jumpstart.foodorderingsystem.security.JwtUtil;

import java.util.stream.Collectors;

import java.util.List;

/*
 * This class contains the business logic
 * for registering new users.
 */
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(

            UserRepository userRepository,

            RoleRepository roleRepository,

            PasswordEncoder passwordEncoder,

            JwtUtil jwtUtil) {

        this.userRepository = userRepository;

        this.roleRepository = roleRepository;

        this.passwordEncoder = passwordEncoder;

        this.jwtUtil = jwtUtil;

    }

    @Override
    public Response<String> register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {

            return Response.error(
                    400,
                    "Email already registered"
            );
        }

        // Find CUSTOMER role
        Role customerRole = roleRepository.findByName("CUSTOMER")
                .orElseThrow(() ->
                        new RuntimeException("CUSTOMER role not found"));

        // Create a new user
        User user = new User();

        user.setName(request.getName());

        user.setEmail(request.getEmail());

        // Encrypt password before saving
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user.setPhoneNumber(request.getPhoneNumber());

        user.setAddress(request.getAddress());

        // Every new user becomes CUSTOMER
        user.setRoles(List.of(customerRole));

        userRepository.save(user);

        return Response.success(
                "Registration successful",
                "User registered successfully"
        );
    }
    /*
     * Login user.
     */
    @Override
    public Response<LoginResponse> login(LoginRequest request) {

        /*
         * Find the user.
         */
        User user = userRepository

                .findByEmail(request.getEmail())

                .orElse(null);

        /*
         * IMPORTANT
         *
         * Never tell the attacker
         * whether the email OR password
         * is wrong.
         */
        if (user == null) {

            return Response.error(

                    400,

                    "Invalid credentials"

            );

        }

        /*
         * Check whether account
         * is active.
         */
        if (!user.isActive()) {

            return Response.error(

                    400,

                    "Account inactive. Please contact support."

            );

        }

        /*
         * Compare password.
         *
         * BCrypt compares the
         * plain password against
         * the encrypted password.
         */
        if (!passwordEncoder.matches(

                request.getPassword(),

                user.getPassword()

        )) {

            return Response.error(

                    400,

                    "Invalid credentials"

            );

        }

        /*
         * Password correct.
         *
         * Generate JWT.
         */
        String token = jwtUtil.generateToken(

                user.getEmail()

        );

        /*
         * Build response.
         */
        LoginResponse response =

                new LoginResponse(

                        token,

                        user.getEmail(),

                        user.getName(),

                        user.getRoles()

                                .stream()

                                .map(role -> role.getName())

                                .collect(Collectors.toList())

                );

        return Response.success(

                "Login successful",

                response

        );

    }

}
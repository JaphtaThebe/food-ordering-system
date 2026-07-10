package com.jumpstart.foodorderingsystem.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jumpstart.foodorderingsystem.response.Response;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

/*
 * Called when an authenticated user
 * does not have permission to access
 * a protected resource.
 */
@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public void handle(
            HttpServletRequest request,
            HttpServletResponse response,
            AccessDeniedException accessDeniedException)
            throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_FORBIDDEN);
        response.setContentType("application/json");

        Response<String> body = Response.error(
                403,
                "Access denied"
        );

        objectMapper.writeValue(
                response.getOutputStream(),
                body
        );
    }
}
package com.jumpstart.foodorderingsystem.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jumpstart.foodorderingsystem.response.Response;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

/*
 * Called whenever someone tries to access
 * a protected endpoint without logging in.
 *
 * Instead of returning Spring Security's
 * default HTML error page, this class
 * returns a JSON response.
 */
@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    private final ObjectMapper objectMapper;

    public JwtAuthenticationEntryPoint(ObjectMapper objectMapper) {

        this.objectMapper = objectMapper;

    }

    @Override
    public void commence(

            HttpServletRequest request,

            HttpServletResponse response,

            AuthenticationException authException)

            throws IOException, ServletException {

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);

        response.setContentType("application/json");

        Response<String> body = Response.error(

                401,

                "Authentication required"

        );

        objectMapper.writeValue(

                response.getOutputStream(),

                body

        );

    }

}
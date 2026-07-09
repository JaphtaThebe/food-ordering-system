package com.jumpstart.foodorderingsystem.security;

import com.jumpstart.foodorderingsystem.service.CustomUserDetailsService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/*
 * This filter runs ONCE for every request.
 *
 * Its job is:
 *
 * 1. Read Authorization header
 * 2. Extract JWT token
 * 3. Validate token
 * 4. Load user
 * 5. Tell Spring Security
 *    who is making the request.
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtUtil jwtUtil;

    private final CustomUserDetailsService customUserDetailsService;

    public JwtAuthenticationFilter(
            JwtUtil jwtUtil,
            CustomUserDetailsService customUserDetailsService) {

        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = customUserDetailsService;
    }

    @Override
    protected void doFilterInternal(

            HttpServletRequest request,

            HttpServletResponse response,

            FilterChain filterChain)

            throws ServletException, IOException {

        /*
         * Read Authorization header.
         */
        String authHeader = request.getHeader("Authorization");

        /*
         * If no header
         * continue request.
         */
        if (authHeader == null ||
                !authHeader.startsWith("Bearer ")) {

            filterChain.doFilter(request, response);

            return;
        }

        /*
         * Remove "Bearer "
         */
        String token = authHeader.substring(7);

        try {

            /*
             * Read email.
             */
            String email = jwtUtil.extractEmail(token);

            /*
             * Authenticate only if nobody
             * has already authenticated.
             */
            if (email != null &&
                    SecurityContextHolder
                            .getContext()
                            .getAuthentication() == null) {

                UserDetails userDetails =

                        customUserDetailsService
                                .loadUserByUsername(email);

                /*
                 * Verify token.
                 */
                if (jwtUtil.validateToken(token)) {

                    UsernamePasswordAuthenticationToken authentication =

                            new UsernamePasswordAuthenticationToken(

                                    userDetails,

                                    null,

                                    userDetails.getAuthorities()

                            );

                    authentication.setDetails(

                            new WebAuthenticationDetailsSource()

                                    .buildDetails(request)

                    );

                    SecurityContextHolder

                            .getContext()

                            .setAuthentication(authentication);

                }

            }

        }
        catch (Exception ignored) {

            /*
             * Invalid token.
             *
             * Ignore it.
             * Continue anonymously.
             */

        }

        filterChain.doFilter(request, response);

    }

}
package com.jumpstart.foodorderingsystem.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;


import java.util.List;

/*
 * This class configures Spring Security.
 */
@Configuration
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;

    private final JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint;

    private final JwtAccessDeniedHandler jwtAccessDeniedHandler;

    public SecurityConfig(

            JwtAuthenticationFilter jwtAuthenticationFilter,

            JwtAuthenticationEntryPoint jwtAuthenticationEntryPoint,

            JwtAccessDeniedHandler jwtAccessDeniedHandler) {

        this.jwtAuthenticationFilter = jwtAuthenticationFilter;

        this.jwtAuthenticationEntryPoint = jwtAuthenticationEntryPoint;

        this.jwtAccessDeniedHandler = jwtAccessDeniedHandler;

    }

    /*
     * BCrypt Password Encoder.
     */
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();

    }

    /*
     * Allow requests from the React frontend.
     */
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration = new CorsConfiguration();

        configuration.setAllowedOrigins(

                List.of("http://localhost:5173")

        );

        configuration.setAllowedMethods(

                List.of(

                        "GET",
                        "POST",
                        "PUT",
                        "DELETE"

                )

        );

        configuration.setAllowedHeaders(

                List.of("*")

        );

        configuration.setAllowCredentials(true);

        UrlBasedCorsConfigurationSource source =

                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(

                "/**",

                configuration

        );

        return source;

    }

    /*
     * Needed later by Spring Security.
     */
    @Bean
    public AuthenticationManager authenticationManager(

            AuthenticationConfiguration configuration)

            throws Exception {

        return configuration.getAuthenticationManager();

    }

    @Bean
    public SecurityFilterChain securityFilterChain(

            HttpSecurity http)

            throws Exception {

        http

                /*
                 * Enable CORS.
                 */
                .cors(Customizer.withDefaults())

                /*
                 * Disable CSRF.
                 */
                .csrf(csrf -> csrf.disable())

                /*
                 * REST API uses JWT.
                 */
                .sessionManagement(session ->

                        session.sessionCreationPolicy(

                                SessionCreationPolicy.STATELESS))

                /*
                 * Custom JSON responses.
                 */
                .exceptionHandling(exception ->

                        exception

                                .authenticationEntryPoint(

                                        jwtAuthenticationEntryPoint

                                )

                                .accessDeniedHandler(

                                        jwtAccessDeniedHandler

                                )

                )

                /*
                 * Authorization rules.
                 */
                .authorizeHttpRequests(auth -> auth

                        /*
                         * Public endpoints.
                         */
                        .requestMatchers(

                                "/api/auth/register",
                                "/api/auth/login"

                        ).permitAll()

                        /*
                         * Anyone can view categories.
                         */
                        .requestMatchers(

                                org.springframework.http.HttpMethod.GET,

                                "/api/categories/**"

                        ).permitAll()

                        /*
                         * Anyone can view menu.
                         */
                        .requestMatchers(

                                org.springframework.http.HttpMethod.GET,

                                "/api/menu/**"

                        ).permitAll()

                        /*
                         * Anyone can view reviews.
                         */
                        .requestMatchers(

                                org.springframework.http.HttpMethod.GET,

                                "/api/reviews/**"

                        ).permitAll()

                        /*
                         * Category management.
                         */
                        .requestMatchers(

                                org.springframework.http.HttpMethod.POST,

                                "/api/categories/**"

                        ).hasRole("ADMIN")

                        .requestMatchers(

                                org.springframework.http.HttpMethod.PUT,

                                "/api/categories/**"

                        ).hasRole("ADMIN")

                        .requestMatchers(

                                org.springframework.http.HttpMethod.DELETE,

                                "/api/categories/**"

                        ).hasRole("ADMIN")

                        /*
                         * Menu management.
                         */
                        .requestMatchers(

                                org.springframework.http.HttpMethod.POST,

                                "/api/menu/**"

                        ).hasRole("ADMIN")

                        .requestMatchers(

                                org.springframework.http.HttpMethod.PUT,

                                "/api/menu/**"

                        ).hasRole("ADMIN")

                        .requestMatchers(

                                org.springframework.http.HttpMethod.DELETE,

                                "/api/menu/**"

                        ).hasRole("ADMIN")

                        /*
                         * Everything else requires login.
                         */
                        .anyRequest()

                        .authenticated()

                )

                /*
                 * JWT Filter.
                 */
                .addFilterBefore(

                        jwtAuthenticationFilter,

                        UsernamePasswordAuthenticationFilter.class

                )

                .httpBasic(Customizer.withDefaults());

        return http.build();

    }

}
package com.jumpstart.foodorderingsystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

/*
 * This class stores objects (Beans)
 * that Spring can use anywhere.
 */
@Configuration
public class AppConfig {

    /*
     * BCrypt converts a normal password
     * into a secure encrypted password.
     *
     * Example:
     *
     * hello123
     *
     * becomes
     *
     * $2a$10$K....
     *
     */
   /* @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }
*/
}
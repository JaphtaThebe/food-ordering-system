package com.jumpstart.foodorderingsystem.repository;

import com.jumpstart.foodorderingsystem.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * This repository talks to the users table.
 * Spring automatically writes the SQL for us.
 */
public interface UserRepository extends JpaRepository<User, Long> {

    /*
     * Find a user using their email.
     */
    Optional<User> findByEmail(String email);

    /*
     * Check if an email already exists.
     */
    boolean existsByEmail(String email);
}
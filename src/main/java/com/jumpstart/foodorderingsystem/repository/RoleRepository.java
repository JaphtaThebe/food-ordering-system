package com.jumpstart.foodorderingsystem.repository;

import com.jumpstart.foodorderingsystem.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/*
 * This repository talks to the roles table.
 */
public interface RoleRepository extends JpaRepository<Role, Long> {

    /*
     * Used to find ADMIN or CUSTOMER.
     */
    Optional<Role> findByName(String name);

}
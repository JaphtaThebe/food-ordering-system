package com.jumpstart.foodorderingsystem.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/*
 * This class represents a person
 * who can log into our application.
 */

@Entity
@Table(name = "users")
public class User {

    // Unique ID generated automatically
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Person's full name
    @Column(nullable = false)
    private String name;

    // Email must be unique.
    // Two users cannot have the same email.
    @Column(nullable = false, unique = true)
    private String email;

    // Password will NOT be stored as plain text.
    // It will contain a BCrypt hash.
    @Column(nullable = false)
    private String password;

    private String phoneNumber;

    private String address;

    private String profileUrl;

    // Every account starts active.
    private boolean active = true;

    // Automatically stores when account was created.
    private LocalDateTime createdAt;

    /*
     * Many users can have many roles.
     *
     * Example
     *
     * John
     *   ADMIN
     *   CUSTOMER
     *
     * Sarah
     *   CUSTOMER
     *
     */
    @ManyToMany(fetch = FetchType.EAGER)

    @JoinTable(
            name = "users_roles",

            joinColumns = @JoinColumn(name = "user_id"),

            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private List<Role> roles = new ArrayList<>();

    /*
     * This method runs automatically
     * before saving a new user.
     */
    @PrePersist
    public void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public User() {
    }

    // ===== Getters and Setters =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    // BCrypt password goes here
    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getProfileUrl() {
        return profileUrl;
    }

    public void setProfileUrl(String profileUrl) {
        this.profileUrl = profileUrl;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Role> getRoles() {
        return roles;
    }
    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }
}
package com.jumpstart.foodorderingsystem.entity;

import jakarta.persistence.*;

/*
 * A Role is simply a permission.
 *
 * Examples:
 * ADMIN
 * CUSTOMER
 *
 * One user can have many roles.
 * Many users can also share the same role.
 */

@Entity
@Table(name = "roles")
public class Role {

    // Primary Key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ADMIN or CUSTOMER
    @Column(nullable = false, unique = true)
    private String name;

    public Role() {
    }

    public Role(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for role name
    public String getName() {
        return name;
    }

    // Setter for role name
    public void setName(String name) {
        this.name = name;
    }
}
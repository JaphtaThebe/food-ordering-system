package com.jumpstart.foodorderingsystem.dto;

//DTO used to transfer category data between layers without exposing the entity directly
public class DataTransferObject {
    private Long id;

    private String name;

    public DataTransferObject() {
    }

    public DataTransferObject(Long id, String name) {
        this.id = id;
        this.name = name;
    }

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

}

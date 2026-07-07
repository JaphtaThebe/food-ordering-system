package com.jumpstart.foodorderingsystem.exception;

//custom exception used when a requested menu item cannot be found
public class MenuNotFoundException extends RuntimeException {

    public MenuNotFoundException(String message) {
        super(message);
    }

}
package com.jumpstart.foodorderingsystem.exception;

//custom exception used when a requested category class cannot be found
public class CategoryNotFoundException extends RuntimeException {

    public CategoryNotFoundException(String message) {
        super(message);
    }


}

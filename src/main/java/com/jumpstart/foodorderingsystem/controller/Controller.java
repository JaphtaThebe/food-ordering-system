package com.jumpstart.foodorderingsystem.controller;

import com.jumpstart.foodorderingsystem.dto.DataTransferObject;
import com.jumpstart.foodorderingsystem.service.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
//this class this responsible for handling HTTP requests related to categories.
@RestController
public class Controller {

    private final Service categoryService;

    public Controller(Service categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/api/category")
    public List<DataTransferObject> getAllCategories() {
        return categoryService.getAllCategories();
    }
}

package com.jumpstart.foodorderingsystem.controller;

import com.jumpstart.foodorderingsystem.dto.DataTransferObject;
import com.jumpstart.foodorderingsystem.service.Service;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import java.util.List;
//this class this responsible for handling HTTP requests related to categories.
@RestController
public class Controller {

    private final Service categoryService;

    public Controller(Service categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/api/categories")
    public List<DataTransferObject> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/api/categories/{id}")
    public DataTransferObject getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }

    @PostMapping("/api/categories")
    public ResponseEntity<DataTransferObject> addCategory(
            @RequestBody @Valid DataTransferObject dto) {

        DataTransferObject category =
                categoryService.addCategory(dto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(category);
    }
}

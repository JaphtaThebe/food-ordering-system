package com.jumpstart.foodorderingsystem.controller;

import com.jumpstart.foodorderingsystem.dto.DataTransferObject;
import com.jumpstart.foodorderingsystem.service.Service;
import com.jumpstart.foodorderingsystem.response.Response;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
//this class this responsible for handling HTTP requests related to categories.
@RestController
public class Controller {

    private final Service categoryService;

    public Controller(Service categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/api/categories")
    public ResponseEntity<Response<List<DataTransferObject>>> getAllCategories() {

        List<DataTransferObject> categories = categoryService.getAllCategories();

        return ResponseEntity.ok(
                Response.success("Categories retrieved successfully", categories)
        );
    }
    @GetMapping("/api/categories/{id}")
    public ResponseEntity<Response<DataTransferObject>> getCategoryById(
            @PathVariable Long id) {

        DataTransferObject category = categoryService.getCategoryById(id);

        return ResponseEntity.ok(
                Response.success("Category retrieved", category)
        );
    }


    @PostMapping("/api/categories")
    public ResponseEntity<Response<DataTransferObject>> addCategory(
            @RequestBody @Valid DataTransferObject dto) {

        DataTransferObject savedCategory = categoryService.addCategory(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        Response.success("Category created successfully", savedCategory)
                );
    }

    @PutMapping("/api/categories/{id}")
    public ResponseEntity<Response<DataTransferObject>> updateCategory(
            @PathVariable Long id,
            @RequestBody @Valid DataTransferObject dto) {

        DataTransferObject updatedCategory =
                categoryService.updateCategory(id, dto);

        return ResponseEntity.ok(
                Response.success("Category updated successfully", updatedCategory)
        );
    }

    @DeleteMapping("/api/categories/{id}")
    public ResponseEntity<Response<Object>> deleteCategory(
            @PathVariable Long id) {

        categoryService.deleteCategory(id);

        return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(
                        Response.success("Category deleted successfully", null)
                );
    }
}

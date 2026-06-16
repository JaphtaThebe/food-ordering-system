package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.DataTransferObject;
import com.jumpstart.foodorderingsystem.entity.Category;
import com.jumpstart.foodorderingsystem.repository.CategoryRepository;

import java.util.List;
import java.util.stream.Collectors;
//this class retrieves category data from repository and converts entities into DataAccessObject
@org.springframework.stereotype.Service
public class CategoryServiceImpl implements Service{

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<DataTransferObject> getAllCategories() {
        List<Category> categories = categoryRepository.findAll();

        return categories.stream()
                .map(category -> new DataTransferObject(
                        category.getId(),
                        category.getName()))
                .collect(Collectors.toList());
    }
}

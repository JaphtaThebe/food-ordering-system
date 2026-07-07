package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.DataTransferObject;
import com.jumpstart.foodorderingsystem.entity.Category;
import com.jumpstart.foodorderingsystem.exception.CategoryNotFoundException;
import com.jumpstart.foodorderingsystem.repository.CategoryRepository;
import com.jumpstart.foodorderingsystem.repository.MenuRepository;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.List;
import java.util.stream.Collectors;
//this class retrieves category data from repository and converts entities into DataAccessObject
@org.springframework.stereotype.Service

public class CategoryServiceImpl implements Service{

    private final CategoryRepository categoryRepository;
    private final MenuRepository menuRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository,
                               MenuRepository menuRepository) {

        this.categoryRepository = categoryRepository;
        this.menuRepository = menuRepository;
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


    @Override
    public DataTransferObject getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category not found"));

        DataTransferObject dto = new DataTransferObject();
        dto.setId(category.getId());
        dto.setName(category.getName());

        return dto;
    }
    @Override
    public DataTransferObject addCategory(DataTransferObject dto) {

        Category category = new Category();
        category.setName(dto.getName());

        Category savedCategory = categoryRepository.save(category);

        DataTransferObject response = new DataTransferObject();
        response.setId(savedCategory.getId());
        response.setName(savedCategory.getName());

        return response;
    }
    @Override
    public DataTransferObject updateCategory(Long id, DataTransferObject dto) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found"));

        category.setName(dto.getName());

        Category updatedCategory = categoryRepository.save(category);

        return new DataTransferObject(
                updatedCategory.getId(),
                updatedCategory.getName()
        );
    }
   /* @Override
    public void deleteCategory(Long id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found"));

        //do not allow deleting a category that still has menu items
        if (menuRepository.existsByCategoryId(id)) {
            throw new IllegalStateException(
                    "Cannot delete category because it still contains menu items.");
        }

        categoryRepository.delete(category);

    }*/
   @Override
   public void deleteCategory(Long id) {

       Category category = categoryRepository.findById(id)
               .orElseThrow(() ->
                       new CategoryNotFoundException("Category not found"));

       //Check whether this category still has menu items
       if (!menuRepository.findAll().stream()
               .filter(menu -> menu.getCategory() != null)
               .filter(menu -> menu.getCategory().getId().equals(id))
               .toList()
               .isEmpty()) {

           throw new DataIntegrityViolationException(
                   "Category still contains menu items");
       }

       categoryRepository.delete(category);
   }
}

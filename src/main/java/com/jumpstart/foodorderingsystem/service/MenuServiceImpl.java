package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.MenuDto;
import com.jumpstart.foodorderingsystem.entity.Category;
import com.jumpstart.foodorderingsystem.entity.Menu;
import com.jumpstart.foodorderingsystem.exception.CategoryNotFoundException;
import com.jumpstart.foodorderingsystem.exception.MenuNotFoundException;
import com.jumpstart.foodorderingsystem.repository.CategoryRepository;
import com.jumpstart.foodorderingsystem.repository.MenuRepository;
import com.jumpstart.foodorderingsystem.response.Response;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;


import java.util.ArrayList;
import java.util.List;

//this class contains all the business logic for menu items
@Service
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;
    private final CategoryRepository categoryRepository;

    public MenuServiceImpl(MenuRepository menuRepository,
                           CategoryRepository categoryRepository) {
        this.menuRepository = menuRepository;
        this.categoryRepository = categoryRepository;
    }

    //create a new menu item
    @Override
    public Response<MenuDto> createMenu(MenuDto dto) {

        //first make sure the category exists
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found"));

        //create a new menu object
        Menu menu = mapToEntity(dto, category);

        //save it to the database
        Menu savedMenu = menuRepository.save(menu);

        return Response.success(
                "Menu created successfully",
                mapToDto(savedMenu)
        );
    }

    //retrieve all menu items with filtering, pagination and sorting
    @Override
    public Response<Page<MenuDto>> getAllMenus(
            Long categoryId,
            String search,
            Integer page,
            Integer size,
            String sort) {

        //split the sort parameter for example "price,desc"
        String[] sortParts = sort.split(",");

        String sortField = sortParts[0];

        Sort.Direction direction =
                (sortParts.length > 1 &&
                        sortParts[1].equalsIgnoreCase("desc"))
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable =
                PageRequest.of(page, size, Sort.by(direction, sortField));

        //build filters only when the user supplies them
        Specification<Menu> specification = (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            //filter by category
            if (categoryId != null) {
                predicates.add(
                        cb.equal(root.get("category").get("id"), categoryId)
                );
            }

            //search by menu name
            if (search != null && !search.isBlank()) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                "%" + search.toLowerCase() + "%"
                        )
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };

        Page<MenuDto> menus =
                menuRepository.findAll(specification, pageable)
                        .map(this::mapToDto);

        return Response.success(
                "Menus retrieved successfully",
                menus
        );
    }

    //retrieve one menu item
    @Override
    public Response<MenuDto> getMenuById(Long id) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() ->
                        new MenuNotFoundException("Menu not found"));

        return Response.success(
                "Menu retrieved successfully",
                mapToDto(menu)
        );
    }

    //update an existing menu item
    @Override
    public Response<MenuDto> updateMenu(Long id, MenuDto dto) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() ->
                        new MenuNotFoundException("Menu not found"));

        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() ->
                        new CategoryNotFoundException("Category not found"));

        menu.setName(dto.getName());
        menu.setDescription(dto.getDescription());
        menu.setPrice(dto.getPrice());
        menu.setImageUrl(dto.getImageUrl());
        menu.setCategory(category);

        Menu updatedMenu = menuRepository.save(menu);

        return Response.success(
                "Menu updated successfully",
                mapToDto(updatedMenu)
        );
    }

    //delete a menu item
    @Override
    public Response<String> deleteMenu(Long id) {

        Menu menu = menuRepository.findById(id)
                .orElseThrow(() ->
                        new MenuNotFoundException("Menu not found"));

        menuRepository.delete(menu);

        return Response.success(
                "Menu deleted successfully",
                "Menu deleted successfully"
        );
    }

    //convert Menu entity into MenuDto
    private MenuDto mapToDto(Menu menu) {

        MenuDto dto = new MenuDto();

        dto.setId(menu.getId());
        dto.setName(menu.getName());
        dto.setDescription(menu.getDescription());
        dto.setPrice(menu.getPrice());
        dto.setImageUrl(menu.getImageUrl());

        if (menu.getCategory() != null) {

            dto.setCategoryId(menu.getCategory().getId());
            dto.setCategoryName(menu.getCategory().getName());

        }

        return dto;
    }

    //convert MenuDto into Menu entity
    private Menu mapToEntity(MenuDto dto, Category category) {

        Menu menu = new Menu();

        menu.setName(dto.getName());
        menu.setDescription(dto.getDescription());
        menu.setPrice(dto.getPrice());
        menu.setImageUrl(dto.getImageUrl());

        //attach the category to the menu
        menu.setCategory(category);

        return menu;
    }

}
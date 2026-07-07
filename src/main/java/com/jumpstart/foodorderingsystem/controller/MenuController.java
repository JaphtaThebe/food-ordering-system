package com.jumpstart.foodorderingsystem.controller;

import com.jumpstart.foodorderingsystem.dto.MenuDto;
import com.jumpstart.foodorderingsystem.response.Response;
import com.jumpstart.foodorderingsystem.service.MenuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

//this class handles all HTTP requests related to menu items
@RestController
@RequestMapping("/api/menu")
@RequiredArgsConstructor
public class MenuController {

    private final MenuService menuService;

    //create a new menu item
    @PostMapping
    public ResponseEntity<Response<MenuDto>> create(
            @RequestBody @Valid MenuDto dto) {

        return ResponseEntity.ok(
                menuService.createMenu(dto)
        );
    }

    //retrieve all menu items with optional filtering, paging and sorting
    @GetMapping
    public ResponseEntity<Response<Page<MenuDto>>> all(

            @RequestParam(required = false) Long categoryId,

            @RequestParam(required = false) String search,

            @RequestParam(defaultValue = "0") Integer page,

            @RequestParam(defaultValue = "10") Integer size,

            @RequestParam(defaultValue = "id,asc") String sort) {

        return ResponseEntity.ok(

                menuService.getAllMenus(
                        categoryId,
                        search,
                        page,
                        size,
                        sort)
        );
    }

    //retrieve one menu item using its id
    @GetMapping("/{id}")
    public ResponseEntity<Response<MenuDto>> byId(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                menuService.getMenuById(id)
        );
    }

    //update an existing menu item
    @PutMapping("/{id}")
    public ResponseEntity<Response<MenuDto>> update(
            @PathVariable Long id,
            @RequestBody @Valid MenuDto dto) {

        return ResponseEntity.ok(
                menuService.updateMenu(id, dto)
        );
    }

    //delete a menu item
    @DeleteMapping("/{id}")
    public ResponseEntity<Response<String>> delete(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                menuService.deleteMenu(id)
        );
    }

}
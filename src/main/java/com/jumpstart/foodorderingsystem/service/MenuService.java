package com.jumpstart.foodorderingsystem.service;

import com.jumpstart.foodorderingsystem.dto.MenuDto;
import com.jumpstart.foodorderingsystem.response.Response;
import org.springframework.data.domain.Page;

public interface MenuService {

    //create a new menu item
    Response<MenuDto> createMenu(MenuDto dto);

    //retrieve all menu items with paging, sorting and filtering
    Response<Page<MenuDto>> getAllMenus(
            Long categoryId,
            String search,
            Integer page,
            Integer size,
            String sort
    );

    //retrieve one menu item
    Response<MenuDto> getMenuById(Long id);

    //update a menu item
    Response<MenuDto> updateMenu(Long id, MenuDto dto);

    //delete a menu item
    Response<String> deleteMenu(Long id);

}
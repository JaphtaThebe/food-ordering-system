package com.jumpstart.foodorderingsystem.repository;

import com.jumpstart.foodorderingsystem.entity.Menu;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

//Repo class is responsible for communicating with the menu table
public interface MenuRepository extends JpaRepository<Menu, Long>,
        JpaSpecificationExecutor<Menu> {

    //checks whether a category still has menu items
    boolean existsByCategoryId(Long categoryId);

}
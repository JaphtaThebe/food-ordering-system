package com.jumpstart.foodorderingsystem.repository;

import com.jumpstart.foodorderingsystem.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
//Repo class is responsible for communicating with the category table in the database
public interface CategoryRepository extends JpaRepository<Category, Long> {
}

package com.jumpstart.foodorderingsystem.config;

import com.jumpstart.foodorderingsystem.entity.Category;
import com.jumpstart.foodorderingsystem.entity.Menu;
import com.jumpstart.foodorderingsystem.repository.CategoryRepository;
import com.jumpstart.foodorderingsystem.repository.MenuRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.jumpstart.foodorderingsystem.entity.Role;
import com.jumpstart.foodorderingsystem.repository.RoleRepository;
import java.math.BigDecimal;

//This class inserts sample data into the database when the application starts.
//It only runs if the database is empty.
@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner loadData(
            CategoryRepository categoryRepository,
            MenuRepository menuRepository,
            RoleRepository roleRepository) {

        return args -> {

            /*
             * ----------------------------------------------------
             * STEP 1
             * Insert roles only if they do not already exist.
             * ----------------------------------------------------
             */

            if (roleRepository.findByName("ADMIN").isEmpty()) {

                Role admin = new Role();
                admin.setName("ADMIN");

                roleRepository.save(admin);
            }

            if (roleRepository.findByName("CUSTOMER").isEmpty()) {

                Role customer = new Role();
                customer.setName("CUSTOMER");

                roleRepository.save(customer);
            }

            /*
             * ----------------------------------------------------
             * STEP 2
             * If categories already exist,
             * don't insert sample categories again.
             * ----------------------------------------------------
             */

            if (categoryRepository.count() == 0) {

                Category burgers = categoryRepository.save(
                        new Category(null, "Burgers"));

                Category pizza = categoryRepository.save(
                        new Category(null, "Pizza"));

                Category drinks = categoryRepository.save(
                        new Category(null, "Drinks"));

                /*
                 * ----------------------------------------------------
                 * STEP 3
                 * Insert sample menu items.
                 * ----------------------------------------------------
                 */

                menuRepository.save(createMenu("Chicken Burger", "Crispy chicken", 55, burgers));
                menuRepository.save(createMenu("Beef Burger", "Double beef", 70, burgers));
                menuRepository.save(createMenu("Cheese Burger", "Cheddar cheese", 60, burgers));
                menuRepository.save(createMenu("Bacon Burger", "Beef and bacon", 80, burgers));

                menuRepository.save(createMenu("Pepperoni Pizza", "Large pizza", 120, pizza));
                menuRepository.save(createMenu("Hawaiian Pizza", "Ham and pineapple", 125, pizza));
                menuRepository.save(createMenu("BBQ Pizza", "BBQ chicken", 130, pizza));
                menuRepository.save(createMenu("Vegetarian Pizza", "Fresh vegetables", 115, pizza));

                menuRepository.save(createMenu("Coke", "330ml", 20, drinks));
                menuRepository.save(createMenu("Sprite", "330ml", 20, drinks));
                menuRepository.save(createMenu("Fanta", "330ml", 20, drinks));
                menuRepository.save(createMenu("Water", "Still water", 15, drinks));
            }
        };
    }

    //Helper method used to create Menu objects.
    //Instead of writing the same code 12 times,
    //we write it once and reuse it.
    private Menu createMenu(
            String name,
            String description,
            double price,
            Category category) {

        Menu menu = new Menu();

        menu.setName(name);
        menu.setDescription(description);
        menu.setPrice(BigDecimal.valueOf(price));
        menu.setImageUrl("https://placehold.co/300x300");
        menu.setCategory(category);

        return menu;
    }

}
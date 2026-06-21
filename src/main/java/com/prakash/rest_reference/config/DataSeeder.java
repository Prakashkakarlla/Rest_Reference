package com.prakash.rest_reference.config;

import com.prakash.rest_reference.entity.Product;
import com.prakash.rest_reference.entity.User;
import com.prakash.rest_reference.repository.ProductRepository;
import com.prakash.rest_reference.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner seed(UserRepository users, ProductRepository products) {
        return args -> {
            if (users.count() == 0) {
                users.saveAll(List.of(
                        new User("Aanya Sharma", "aanya@example.com", User.Status.ACTIVE),
                        new User("Rohan Mehta", "rohan@example.com", User.Status.ACTIVE),
                        new User("Priya Nair", "priya@example.com", User.Status.INACTIVE),
                        new User("Karan Singh", "karan@example.com", User.Status.ACTIVE)
                ));
            }
            if (products.count() == 0) {
                products.saveAll(List.of(
                        new Product("Mechanical Keyboard", "electronics", new BigDecimal("89.99"), true),
                        new Product("USB-C Hub", "electronics", new BigDecimal("39.50"), true),
                        new Product("Standing Desk", "furniture", new BigDecimal("249.00"), false),
                        new Product("Ergonomic Chair", "furniture", new BigDecimal("199.00"), true),
                        new Product("Notebook", "stationery", new BigDecimal("4.99"), true)
                ));
            }
        };
    }
}
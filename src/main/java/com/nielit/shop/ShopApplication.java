package com.nielit.shop;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ShopApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShopApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(ProductRepo productRepo) {
        return args -> {
            productRepo.save(new Product(null, "HP Pavilion 15 Laptop", "Electronics", "Core i5, 16GB RAM, 512GB SSD", 58999.0, 12, "Kolkata Electronics Hub"));
            productRepo.save(new Product(null, "Sony WH-1000XM5", "Audio", "Noise Cancelling Wireless Headphones", 24990.0, 20, "Audio World"));
            productRepo.save(new Product(null, "Samsung Galaxy S24", "Mobiles", "5G Smartphone, 256GB Storage", 74999.0, 8, "Kolkata Electronics Hub"));
            productRepo.save(new Product(null, "Logitech MX Master 3S", "Accessories", "Ergonomic Wireless Mouse", 8995.0, 30, "Tech Store"));
        };
    }
}

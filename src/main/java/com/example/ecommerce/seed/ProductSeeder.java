package com.example.ecommerce.seed;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import jakarta.persistence.Access;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.core.parameters.P;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductSeeder implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        if(productRepository.count()==0){
            List<Product> demoProducts = List.of(
                    new Product(null, "Samsung Galaxy S23", 749.0, "Flagship Android phone", "SmartPhone", 4.7, "Flipkart", 8,List.of("/products/1.jpg")),
                    new Product(null, "OnePlus 11", 699.0, "Premium phone with Hasselblad camera", "SmartPhone", 4.6, "Amazon", 12,List.of("/products/2.jpg")),

                    new Product(null, "Dell Inspiron 14", 649.0, "14-inch laptop with Intel i5", "Laptop", 4.5, "Dell Store", 10,List.of("/products/4.jpg")),
                    new Product(null, "HP Pavilion 15", 799.0, "Powerful laptop with Ryzen 7", "Laptop", 4.6, "HP Store", 7,List.of("/products/5.jpg")),

                    new Product(null, "Apple AirPods Pro 2", 249.0, "Premium noise-cancelling earbuds", "Earbuds", 4.8, "Apple Store", 20,List.of("/products/6.jpg")),
                    new Product(null, "Sony WF-1000XM5", 299.0, "High-quality wireless earbuds", "Earbuds", 4.7, "Amazon", 15,List.of("/products/7.jpg")),

                    new Product(null, "Logitech MX Master 3S", 119.0, "Ergonomic wireless mouse", "Accessories", 4.7, "Amazon", 25,List.of("/products/8.jpg")),
                    new Product(null, "Samsung 27-inch Curved Monitor", 229.0, "Full HD curved display", "Monitor", 4.6, "Samsung Store", 9,List.of("/products/9.jpg")),

                    new Product(null, "Lenovo Tab M10", 199.0, "Affordable Android tablet", "Tablet", 4.3, "Lenovo Store", 18,List.of("/products/10.jpg"))
            );
            productRepository.saveAll(demoProducts);
            System.out.println("Seeded Demo Products");

        }
        else{
            System.out.println("Products Already Exists! Skipping seeder");
        }

    }
}

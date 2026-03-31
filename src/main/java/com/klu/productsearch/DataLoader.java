package com.klu.productsearch;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.klu.productsearch.entity.Product;
import com.klu.productsearch.repository.ProductRepository;

@Configuration
public class DataLoader 
{
    @Bean
    CommandLineRunner loadData(ProductRepository productRepository)
    {
        return args -> 
        {
            if(productRepository.count() == 0)
            {
                productRepository.save(new Product("iPhone 15", "Electronics", 79999));
                productRepository.save(new Product("Samsung TV", "Electronics", 45999));
                productRepository.save(new Product("Nike Shoes", "Footwear", 3999));
                productRepository.save(new Product("Adidas Shoes", "Footwear", 4999));
                productRepository.save(new Product("Wooden Table", "Furniture", 8999));
                productRepository.save(new Product("Office Chair", "Furniture", 6999));
                productRepository.save(new Product("Laptop", "Electronics", 65000));
                productRepository.save(new Product("T-Shirt", "Clothing", 999));
                productRepository.save(new Product("Jeans", "Clothing", 1999));
            }
        };
    }
}
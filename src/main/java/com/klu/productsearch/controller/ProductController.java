package com.klu.productsearch.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.productsearch.entity.Product;
import com.klu.productsearch.repository.ProductRepository;

@RestController
public class ProductController 
{
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category)
    {
        return productRepository.findByCategory(category);
    }

    @GetMapping("/products/filter")
    public List<Product> getProductsByPriceRange(@RequestParam double min, @RequestParam double max)
    {
        return productRepository.findByPriceBetween(min, max);
    }

    @GetMapping("/products/sorted")
    public List<Product> getSortedProducts()
    {
        return productRepository.getAllProductsSortedByPrice();
    }

    @GetMapping("/products/expensive/{price}")
    public List<Product> getExpensiveProducts(@PathVariable double price)
    {
        return productRepository.getProductsAbovePrice(price);
    }

    @GetMapping("/products/jpql/category/{category}")
    public List<Product> getProductsByCategoryJPQL(@PathVariable String category)
    {
        return productRepository.getProductsByCategory(category);
    }
}
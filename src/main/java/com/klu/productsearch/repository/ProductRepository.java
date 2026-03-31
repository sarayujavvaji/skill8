package com.klu.productsearch.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.klu.productsearch.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>
{
    List<Product> findByCategory(String category);

    List<Product> findByPriceBetween(double min, double max);

    @Query("select p from Product p order by p.price asc")
    List<Product> getAllProductsSortedByPrice();

    @Query("select p from Product p where p.price > ?1")
    List<Product> getProductsAbovePrice(double price);

    @Query("select p from Product p where p.category = ?1")
    List<Product> getProductsByCategory(String category);
}
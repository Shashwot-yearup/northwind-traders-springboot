package com.pluralsight.northwindtradersspringboot.repository;

import com.pluralsight.northwindtradersspringboot.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    List<Product> findbyName(String name);
    List<Product> findbyCategory(String category);
    List<Product> findbyPrice(BigDecimal price);
}

package com.ecommerce.inventory.repository;

import com.ecommerce.inventory.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// We tell Spring the Entity type (Product) and the Primary Key type (Long)
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Spring reads this exact method name and automatically writes:
    // SELECT * FROM products WHERE sku = ?
    Product findBySku(String sku);
}
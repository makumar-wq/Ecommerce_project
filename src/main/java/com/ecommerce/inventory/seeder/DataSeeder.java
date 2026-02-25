package com.ecommerce.inventory.seeder;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.model.Product;
import com.ecommerce.inventory.repository.InventoryRepository;
import com.ecommerce.inventory.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

// @Component tells Spring to automatically detect and run this file
@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    public DataSeeder(ProductRepository productRepository, InventoryRepository inventoryRepository) {
        this.productRepository = productRepository;
        this.inventoryRepository = inventoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Only add data if the database is completely empty
        if (productRepository.count() == 0) {

            // 1. Create the Product
            Product testShirt = new Product();
            testShirt.setName("Black Tech T-Shirt");
            testShirt.setSku("TSHIRT-BLK-M");
            testShirt.setPrice(new BigDecimal("29.99"));

            // Save it to the database so it gets an ID
            testShirt = productRepository.save(testShirt);

            // 2. Create the Inventory for this exact product
            Inventory shirtInventory = new Inventory();
            shirtInventory.setProduct(testShirt);
            shirtInventory.setQuantityAvailable(10); // We start with 10 shirts
            shirtInventory.setQuantityReserved(0);

            // Save the inventory
            inventoryRepository.save(shirtInventory);

            System.out.println("🌱 Test data seeded successfully!");
        }
    }
}
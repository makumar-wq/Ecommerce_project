package com.ecommerce.inventory.service;

import com.ecommerce.inventory.model.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    // We bring in our repository (the bridge) so the brain can use it
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    // Here is our all-or-nothing envelope!
    @Transactional
    public boolean reserveProduct(Long productId, int quantityRequested) {

        // 1. Find the inventory AND lock the row using the bouncer we created
        Inventory inventory = inventoryRepository.findByProductIdForUpdate(productId);

        // 2. The logical check we discussed: Do we have enough?
        if (inventory.getQuantityAvailable() >= quantityRequested) {

            // 3. Do the math: move the items from available to reserved
            inventory.setQuantityAvailable(inventory.getQuantityAvailable() - quantityRequested);
            inventory.setQuantityReserved(inventory.getQuantityReserved() + quantityRequested);

            // 4. Save the updated numbers to the database
            inventoryRepository.save(inventory);

            return true; // Success! We reserved it.
        }

        return false; // Not enough stock.
    }
}
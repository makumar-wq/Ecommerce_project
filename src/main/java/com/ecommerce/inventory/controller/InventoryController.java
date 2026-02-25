package com.ecommerce.inventory.controller;

import com.ecommerce.inventory.service.InventoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// 1. This tells Spring: "Make this class a Waiter that speaks JSON over the web."
@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryService inventoryService;

    // The Waiter needs to know who the Chef is
    public InventoryController(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    // 2. This listens for a specific web request: POST /api/inventory/reserve
    @PostMapping("/reserve")
    public ResponseEntity<String> reserveInventory(@RequestParam Long productId, @RequestParam int quantity) {

        // The Waiter hands the request to the Chef (our Service logic)
        boolean success = inventoryService.reserveProduct(productId, quantity);

        if (success) {
            return ResponseEntity.ok("Successfully reserved " + quantity + " items!");
        } else {
            return ResponseEntity.badRequest().body("Not enough stock available.");
        }
    }
}
package com.warehouse.warehousemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.warehouse.warehousemanagement.dto.InventoryRequest;
import com.warehouse.warehousemanagement.entity.Inventory;
import com.warehouse.warehousemanagement.service.InventoryService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;
    @PostMapping
    public Inventory addInventory(@Valid @RequestBody InventoryRequest request){
        return inventoryService.addInventory(request);
    }
    @GetMapping
    public List<Inventory> getAllInventory() {
        return inventoryService.getAllInventory();
    }
    

@GetMapping("/{id}")
public Inventory getInventoryById(@PathVariable Long id) {
    return inventoryService.getInventoryById(id);
}

@DeleteMapping("/{id}")
public String deleteInventory(@PathVariable Long id) {
    return inventoryService.deleteInventory(id);
}

@PutMapping("/{id}")
public Inventory updateInventory(@PathVariable Long id,
                                 @Valid @RequestBody InventoryRequest request) {

    return inventoryService.updateInventory(id, request);
}
}
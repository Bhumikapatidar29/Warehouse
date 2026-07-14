package com.warehouse.warehousemanagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.warehousemanagement.dto.SalesRequest;
import com.warehouse.warehousemanagement.entity.Inventory;
import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Sales;
import com.warehouse.warehousemanagement.exception.InsufficientStockException;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.InventoryRepository;
import com.warehouse.warehousemanagement.repository.ProductRepository;
import com.warehouse.warehousemanagement.repository.SalesRepository;

@Service
public class SalesService {

    @Autowired
    private SalesRepository salesRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private InventoryRepository inventoryRepository;
    
    public Sales addSale(SalesRequest request) {

    	Product product = productRepository.findById(request.getProductId()).orElse(null);

    	if (product == null) {
    	    throw new ResourceNotFoundException("Product not found");
    	}
        Optional<Inventory> inventoryOptional =
                inventoryRepository.findByProduct(product);
        
        if (!inventoryOptional.isPresent()) {
            throw new ResourceNotFoundException("Inventory not found");
        }
        Inventory inventory = inventoryOptional.get();
        if (inventory.getStockQuantity() < request.getQuantity()) {
            throw new InsufficientStockException("Insufficient Stock");
        }
        Sales sales = new Sales();

        sales.setProduct(product);
        sales.setQuantity(request.getQuantity());
        sales.setSalePrice(request.getSalePrice());
        sales.setSaleDate(request.getSaleDate());

        salesRepository.save(sales);
        
        inventory.setStockQuantity(
                inventory.getStockQuantity() - request.getQuantity());

        inventoryRepository.save(inventory);

        return sales;
    }
}
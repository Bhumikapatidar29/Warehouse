package com.warehouse.warehousemanagement.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.warehousemanagement.dto.InventoryRequest;
import com.warehouse.warehousemanagement.entity.Inventory;
import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.InventoryRepository;
import com.warehouse.warehousemanagement.repository.ProductRepository;
import com.warehouse.warehousemanagement.repository.SupplierRepository;

@Service
public class InventoryService {

    @Autowired
    private InventoryRepository inventoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SupplierRepository supplierRepository;

    public Inventory addInventory(InventoryRequest request) {

        Product product = productRepository.findById(request.getProductId()).orElse(null);

        Supplier supplier = supplierRepository.findById(request.getSupplierId()).orElse(null);

        if (product == null) {
            throw new ResourceNotFoundException("Product not found");
        }

        if (supplier == null) {
            throw new ResourceNotFoundException("Supplier not found");
        }

        Inventory inventory = new Inventory();

        inventory.setProduct(product);
        inventory.setSupplier(supplier);
        inventory.setStockQuantity(request.getStockQuantity());

        return inventoryRepository.save(inventory);
    }
    
    public List<Inventory> getAllInventory() {
        return inventoryRepository.findAll();
    }
    
    
    public Inventory getInventoryById(Long id) {

        return inventoryRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Inventory not found with id : " + id));
    }
        public String deleteInventory(Long id) {

        Inventory inventory = inventoryRepository.findById(id).orElse(null);

        if (inventory == null) {
            throw new ResourceNotFoundException("Inventory not found with id : " + id);
        }

        inventoryRepository.deleteById(id);
        return "Inventory deleted successfully";
    }
        
        
        
        public Inventory updateInventory(Long id, InventoryRequest request) {

            Inventory inventory = inventoryRepository.findById(id).orElse(null);

            if (inventory == null) {
                throw new ResourceNotFoundException("Inventory not found with id : " + id);
            }
            Product product = productRepository.findById(request.getProductId()).orElse(null);

            Supplier supplier = supplierRepository.findById(request.getSupplierId()).orElse(null);

            if (product == null) {
                throw new ResourceNotFoundException("Product not found");
            }

            if (supplier == null) {
                throw new ResourceNotFoundException("Supplier not found");
            }
            inventory.setProduct(product);
            inventory.setSupplier(supplier);
            inventory.setStockQuantity(request.getStockQuantity());

            return inventoryRepository.save(inventory);
        }
        
}
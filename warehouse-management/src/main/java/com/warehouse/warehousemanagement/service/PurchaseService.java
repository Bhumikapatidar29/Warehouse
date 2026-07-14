package com.warehouse.warehousemanagement.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.warehousemanagement.dto.PurchaseRequest;
import com.warehouse.warehousemanagement.entity.Inventory;
import com.warehouse.warehousemanagement.entity.Product;
import com.warehouse.warehousemanagement.entity.Purchase;
import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.InventoryRepository;
import com.warehouse.warehousemanagement.repository.ProductRepository;
import com.warehouse.warehousemanagement.repository.PurchaseRepository;
import com.warehouse.warehousemanagement.repository.SupplierRepository;

@Service
public class PurchaseService {

	
    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private ProductRepository productRepository;        
    
    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private InventoryRepository inventoryRepository;
    
    public Purchase addPurchase(PurchaseRequest request) {

    	Product product = productRepository.findById(request.getProductId()).orElse(null);

    	if (product == null) {
    	    throw new ResourceNotFoundException("Product not found");
    	}
    	Supplier supplier = supplierRepository.findById(request.getSupplierId()).orElse(null);
    	if (supplier == null) {
    	    throw new ResourceNotFoundException("Supplier not found");
    	}
        Purchase purchase = new Purchase();

        purchase.setProduct(product);
        purchase.setSupplier(supplier);
        purchase.setQuantity(request.getQuantity());
        purchase.setPurchasePrice(request.getPurchasePrice());
        purchase.setPurchaseDate(request.getPurchaseDate());

        purchaseRepository.save(purchase);
        
        
        
        
        Optional<Inventory> inventoryOptional = inventoryRepository.findByProduct(product);

        if (inventoryOptional.isPresent()) {

            Inventory inventory = inventoryOptional.get();

            inventory.setStockQuantity(
                    inventory.getStockQuantity() + request.getQuantity());

            inventoryRepository.save(inventory);

        } else {

            Inventory inventory = new Inventory();

            inventory.setProduct(product);
            inventory.setSupplier(supplier);
            inventory.setStockQuantity(request.getQuantity());

            inventoryRepository.save(inventory);
        }

        return purchase;
        
    }
    
    

}
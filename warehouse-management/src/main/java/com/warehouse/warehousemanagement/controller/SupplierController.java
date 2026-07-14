package com.warehouse.warehousemanagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.service.SupplierService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/suppliers")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    
    @PostMapping
    public Supplier addSupplier(@Valid @RequestBody Supplier supplier) {
        return supplierService.addSupplier(supplier);
    }

    @GetMapping
    public List<Supplier> getAllSuppliers() {
        return supplierService.getAllSuppliers();
    }

    
    @GetMapping("/{id}")
    public Supplier getSupplierById(@PathVariable Long id) {
        return supplierService.getSupplierById(id);
    }
    
    public Supplier updateSupplier(@PathVariable Long id,
            @Valid @RequestBody Supplier supplier) {

        return supplierService.updateSupplier(id, supplier);
    }
    
    @DeleteMapping("/{id}")
    public String deleteSupplier(@PathVariable Long id) {
        return supplierService.deleteSupplier(id);
    }
}
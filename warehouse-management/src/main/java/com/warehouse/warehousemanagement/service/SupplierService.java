package com.warehouse.warehousemanagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.warehouse.warehousemanagement.entity.Supplier;
import com.warehouse.warehousemanagement.exception.ResourceNotFoundException;
import com.warehouse.warehousemanagement.repository.SupplierRepository;

@Service
public class SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    
    public Supplier addSupplier(Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    
    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    
    public Supplier getSupplierById(Long id) {

        return supplierRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Supplier not found with id : " + id));
    }
    
    public Supplier updateSupplier(Long id, Supplier supplier) {

        Supplier existingSupplier = supplierRepository.findById(id).orElse(null);

        if (existingSupplier == null) {
            throw new ResourceNotFoundException("Supplier not found with id : " + id);
        }

        existingSupplier.setSupplierName(supplier.getSupplierName());
        existingSupplier.setContactPerson(supplier.getContactPerson());
        existingSupplier.setEmail(supplier.getEmail());
        existingSupplier.setPhone(supplier.getPhone());
        existingSupplier.setAddress(supplier.getAddress());

        return supplierRepository.save(existingSupplier);
    }
    
    public String deleteSupplier(Long id) {

        Supplier existingSupplier = supplierRepository.findById(id).orElse(null);

        if (existingSupplier == null) {
            throw new ResourceNotFoundException("Supplier not found with id : " + id);
        }
        supplierRepository.deleteById(id);

        return "Supplier deleted successfully";
    }
}
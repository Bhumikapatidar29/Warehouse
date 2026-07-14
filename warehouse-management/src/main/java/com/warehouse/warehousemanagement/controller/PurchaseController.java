package com.warehouse.warehousemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.warehouse.warehousemanagement.dto.PurchaseRequest;
import com.warehouse.warehousemanagement.entity.Purchase;
import com.warehouse.warehousemanagement.service.PurchaseService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping
    public Purchase addPurchase(@Valid @RequestBody PurchaseRequest request){
        return purchaseService.addPurchase(request);
    }
}
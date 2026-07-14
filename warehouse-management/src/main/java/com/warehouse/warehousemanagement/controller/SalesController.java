package com.warehouse.warehousemanagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.warehouse.warehousemanagement.dto.SalesRequest;
import com.warehouse.warehousemanagement.entity.Sales;
import com.warehouse.warehousemanagement.service.SalesService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/sales")
public class SalesController {

    @Autowired
    private SalesService salesService;

    @PostMapping
    public Sales addSale(@Valid @RequestBody SalesRequest request) {
        return salesService.addSale(request);
    }
}
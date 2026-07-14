package com.warehouse.warehousemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.warehouse.warehousemanagement.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}
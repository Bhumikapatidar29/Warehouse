package com.warehouse.warehousemanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.warehouse.warehousemanagement.entity.Sales;

@Repository
public interface SalesRepository extends JpaRepository<Sales, Long> {

}
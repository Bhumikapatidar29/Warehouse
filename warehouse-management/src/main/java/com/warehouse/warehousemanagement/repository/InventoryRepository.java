package com.warehouse.warehousemanagement.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.warehouse.warehousemanagement.entity.Inventory;
import com.warehouse.warehousemanagement.entity.Product;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

	 Optional<Inventory> findByProduct(Product product);
	
}

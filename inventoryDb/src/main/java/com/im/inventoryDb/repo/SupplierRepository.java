package com.im.inventoryDb.repo;

import com.im.inventoryDb.entity.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Long> {
}
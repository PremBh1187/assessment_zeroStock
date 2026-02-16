package com.im.inventoryDb.repo;

import com.im.inventoryDb.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    @Query("""
        SELECT i.supplier.name,
               SUM(i.quantity * i.price)
        FROM Inventory i
        GROUP BY i.supplier.name
        ORDER BY SUM(i.quantity * i.price) DESC
    """)
    List<Object[]> totalValueBySupplier();
}
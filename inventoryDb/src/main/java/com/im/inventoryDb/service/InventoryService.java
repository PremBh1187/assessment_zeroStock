package com.im.inventoryDb.service;


import com.im.inventoryDb.entity.Inventory;
import com.im.inventoryDb.entity.Supplier;
import com.im.inventoryDb.repo.InventoryRepository;
import com.im.inventoryDb.repo.SupplierRepository;
import org.springframework.stereotype.Service;

@Service
public class InventoryService {

    private final InventoryRepository inventoryRepo;
    private final SupplierRepository supplierRepo;

    public InventoryService(InventoryRepository inventoryRepo,
                            SupplierRepository supplierRepo) {
        this.inventoryRepo = inventoryRepo;
        this.supplierRepo = supplierRepo;
    }

    public Inventory saveInventory(Long supplierId, Inventory inv) {

        Supplier supplier = supplierRepo.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        if (inv.getQuantity() < 0)
            throw new RuntimeException("Quantity must be >= 0");

        if (inv.getPrice() <= 0)
            throw new RuntimeException("Price must be > 0");

        inv.setSupplier(supplier);
        return inventoryRepo.save(inv);
    }
}
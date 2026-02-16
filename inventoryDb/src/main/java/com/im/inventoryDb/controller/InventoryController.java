package com.im.inventoryDb.controller;

import com.im.inventoryDb.entity.Inventory;
import com.im.inventoryDb.repo.InventoryRepository;
import com.im.inventoryDb.repo.SupplierRepository;
import com.im.inventoryDb.service.InventoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
public class InventoryController {

    private final InventoryRepository inventoryRepo;
    private final SupplierRepository supplierRepo;

    public InventoryController(InventoryRepository inventoryRepo,
                               SupplierRepository supplierRepo) {
        this.inventoryRepo = inventoryRepo;
        this.supplierRepo = supplierRepo;
    }

    @PostMapping
    public Inventory create(@RequestBody Inventory inventory) {

        // validate supplier exists
        Long supplierId = inventory.getSupplier().getId();

        supplierRepo.findById(supplierId)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        return inventoryRepo.save(inventory);
    }

    @GetMapping
    public List<Inventory> getAll() {
        return inventoryRepo.findAll();
    }
}
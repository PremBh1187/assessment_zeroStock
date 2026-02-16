package com.im.inventoryDb.controller;


import com.im.inventoryDb.entity.Inventory;
import com.im.inventoryDb.entity.Supplier;
import com.im.inventoryDb.repo.SupplierRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplier")
public class SupplierController {

    private final SupplierRepository repo;

    public SupplierController(SupplierRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Supplier create(@RequestBody Supplier supplier) {
        return repo.save(supplier);
    }

    @GetMapping
    public List<Supplier> getAll() {
        return repo.findAll();
    }
}
package com.im.inventoryDb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;

@Entity
@Table(name = "inventory")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String productName;

    @Min(0)
    private int quantity;

    @Positive
    private double price;

    @ManyToOne
    @JoinColumn(name = "supplier_id")
    private Supplier supplier;

    public Inventory() {}

    public Inventory(String productName, int quantity, double price, Supplier supplier) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
        this.supplier = supplier;
    }

    public Long getId() { return id; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
    public Supplier getSupplier() { return supplier; }

    public void setProductName(String productName) { this.productName = productName; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setPrice(double price) { this.price = price; }
    public void setSupplier(Supplier supplier) { this.supplier = supplier; }
}
package com.mani.catalog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "ice_creams")
public class IceCream {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String flavor;
    private Double price;
    private Integer stockQuantity;

    // 1. The Empty Constructor (needed by Spring/JPA)
    public IceCream() {}

    // 2. NEW: The Full Constructor (needed for your DataInitializer)
    public IceCream(String name, String flavor, Double price, Integer stockQuantity) {
        this.name = name;
        this.flavor = flavor;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // Getters and Setters...
    public Long getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getFlavor() { return flavor; }
    public void setFlavor(String flavor) { this.flavor = flavor; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public Integer getStockQuantity() { return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) { this.stockQuantity = stockQuantity; }
}
package com.pluralsight.northwindtradersspringboot.model;


import jakarta.persistence.*;

@Entity
@Table(name = "Products")

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//auto increament
    @Column(name = "ProductID")
    private int productId;

    @Column(name = "ProductName") //goes and look for the column (name = ProductName) in sql data
    private String name;

    @Column(name = "CategoryID")
    private long category;

    @Column(name = "UnitPrice")
    private double unitPrice;


    //Getters and Setters
    public int getProductId() {
        return productId;
    }

    public void setProductId(int productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getCategory() {
        return category;
    }

    public void setCategory(long category) {
        this.category = category;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }
}

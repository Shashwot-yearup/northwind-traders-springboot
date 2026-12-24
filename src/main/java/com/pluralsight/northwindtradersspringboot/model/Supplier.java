package com.pluralsight.northwindtradersspringboot.model;


import jakarta.persistence.*;

@Entity
@Table(name = "Suppliers")

public class Supplier {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "SupplierID")
    private long SupplierId;

    @Column(name = "CompanyName")
    private String SupplierName;

    public long getSupplierId() {
        return SupplierId;
    }

    public void setSupplierId(long supplierId) {
        SupplierId = supplierId;
    }

    public String getSupplierName() {
        return SupplierName;
    }

    public void setSupplierName(String supplierName) {
        SupplierName = supplierName;
    }
}
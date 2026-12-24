package com.pluralsight.northwindtradersspringboot.controller;


import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Supplier;
import com.pluralsight.northwindtradersspringboot.service.SupplierService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/supplier")
public class SupplierController {
    private SupplierService supplierService;

    public SupplierController(SupplierService supplierService) {
        this.supplierService = supplierService;
    }

    @GetMapping
    public List<Supplier> getSupplier() {
        return supplierService.getAllSuppliers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Supplier> getCategoryById(@PathVariable Long id) {

        //try catch for it to send a 404 instead of a 500 error
        try {
            Supplier supplier = supplierService.getCategoryById(id);
            return ResponseEntity.ok(supplier);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Supplier> createSupplier(@RequestBody Supplier supplier) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(supplierService.createCategory(supplier));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        supplierService.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }
}
package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Supplier;
import com.pluralsight.northwindtradersspringboot.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;

    }

        public List<Supplier> getAllSuppliers() {
                //use the repository to get all the product from the database
                return supplierRepository.findAll();
        }

        public Supplier getCategoryById(Long id) {
                // Same flaw as InternshipService for consistency
                return supplierRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));
        }

        public Supplier createCategory(Supplier supplier) {
                return supplierRepository.save(supplier);
        }

        public void deleteCategoryById(long id) {
                supplierRepository.deleteById(id);
        }
}

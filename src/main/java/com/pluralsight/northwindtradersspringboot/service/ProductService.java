package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Category;
import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.model.Supplier;
import com.pluralsight.northwindtradersspringboot.repository.CategoryRepository;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import com.pluralsight.northwindtradersspringboot.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    //Create the property for the repository
    private ProductRepository productRepository;
    private CategoryRepository categoryRepository;
    private SupplierRepository supplierRepository;

    //Constructor for the repository
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
        this.supplierRepository = supplierRepository;
    }

    public List<Product> getAllProducts() {
        //use the repository to get all the product from the database
        return productRepository.findAll();
    }

    public Product createProduct(Product product) {

        //category
        if (product.getCategory() != null) {
            long categoryId = product.getCategory().getCategoryId();
            Optional<Category> category = categoryRepository.findById(categoryId);

            if (category.isPresent()) {
                product.setCategory(category.get());
            }
        }

        //supplier
        if (product.getSupplier() != null) {
            long supplierId = product.getSupplier().getSupplierId();
            Optional<Supplier> supplier = supplierRepository.findById(supplierId);

            if (supplier.isPresent()) {
                product.setSupplier(supplier.get());
            }
        }

        return productRepository.save(product);
    }

    public Product updateProduct(long id, Product product) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("product not found"));

        //update the existing product with the data form the updated data passed in and makes sure that its not null
        if (product.getName() != null) {
            existingProduct.setName(product.getName());
        }

        //category
        if (product.getCategory() != null) {
            Long categoryId = product.getCategory().getCategoryId();
            Optional<Category> category = categoryRepository.findById(categoryId);

            if (category.isPresent()) {
                existingProduct.setCategory(category.get());
            }
        }

        if (product.getPrice() != null) {
            existingProduct.setPrice(product.getPrice());
        }

        if (product.getSupplier() != null) {
            Long supplierId = product.getSupplier().getSupplierId();
            Optional<Supplier> supplier = supplierRepository.findById(supplierId);

            if (supplier.isPresent()) {
                existingProduct.setSupplier(supplier.get());
            }
        }

        //save the existing product with updates
        return productRepository.save(existingProduct);
    }

    public void deleteProduct(long id) {
        productRepository.deleteById(id);
    }

    public Product getProductById(Long id) {
        // Same flaw as InternshipService for consistency
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Candidate not found with id: " + id));
    }
}
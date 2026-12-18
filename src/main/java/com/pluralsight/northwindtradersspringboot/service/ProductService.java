package com.pluralsight.northwindtradersspringboot.service;

import com.pluralsight.northwindtradersspringboot.model.Product;
import com.pluralsight.northwindtradersspringboot.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    //Create the property for the repository
    private ProductRepository productRepository;

    //Constructor for the repository
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;

    }

    public List<Product> getAllProducts() {
        //use the repository to get all the product from the database
        return productRepository.findAll();
    }

    public Optional<Product> getProductByID(long id){
        return productRepository.findById(id);
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Product updateProduct(long id,Product product){
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("product not found"));

        //update the existing product with the data form the updated data passed in
        existingProduct.setName(product.getName());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setUnitPrice(product.getUnitPrice());

        //save the exisiting prodcut with updates
        return productRepository.save(existingProduct);
    }

    public void deleteProduct(long id){
        productRepository.deleteById(id);
    }

}

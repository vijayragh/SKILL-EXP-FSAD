package com.klu.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.klu.model.Product;
import com.klu.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo = repo;
    }

    public Product addProduct(Product product){
        return repo.save(product);
    }

    public List<Product> getAllProducts(){
        return repo.findAll();
    }

    public Product getProductById(Long id){
        return repo.findById(id).orElse(null);
    }

    public Product updateProduct(Long id, Product product){

        Product existing = repo.findById(id).orElse(null);

        if(existing != null){

            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
            existing.setQuantity(product.getQuantity());
            existing.setImageUrl(product.getImageUrl());

            return repo.save(existing);
        }

        return null;
    }

    public void deleteProduct(Long id){
        repo.deleteById(id);
    }

}
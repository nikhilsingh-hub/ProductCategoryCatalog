package com.example.productcatalogservice.services;

import com.example.productcatalogservice.models.Product;

import java.util.List;

public interface iProductService {

    public List<Product> getAllProducts();

    public Product getProductById(Long productId);

    public Product createProduct(Product product);
}

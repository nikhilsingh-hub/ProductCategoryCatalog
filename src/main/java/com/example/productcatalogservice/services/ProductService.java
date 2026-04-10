package com.example.productcatalogservice.services;

import com.example.productcatalogservice.dtos.FakeProductDTO;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Date;
import java.util.List;

@Service
public class ProductService implements iProductService{

    @Autowired
    private WebClient webClient;

    public List<Product> getAllProducts(){
        return null;
    }

    public Product getProductById(Long productId){
        FakeProductDTO fakeProductDTO = webClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .onStatus(HttpStatusCode::is4xxClientError,
                        response -> Mono.error(new RuntimeException("Product not found: " + productId)))
                .onStatus(HttpStatusCode::is5xxServerError,
                        response -> Mono.error(new RuntimeException("External API error, please try again later")))
                .bodyToMono(FakeProductDTO.class)
                .onErrorMap(Exception.class,
                        e -> new RuntimeException("Failed to fetch product: " + e.getMessage()))
                .block();

        if (fakeProductDTO == null) {
            throw new RuntimeException("Product not found: " + productId);
        }

        return from(fakeProductDTO);
    }

    public Product createProduct(Product product){
        return product;
    }

    private Product from(FakeProductDTO fakeProductDTO){
        Product product = new Product();
        Category category = new Category();
        category.setCategoryName(fakeProductDTO.getCategories());
        product.setCategory(category);

        product.setTitle(fakeProductDTO.getTitle());
        product.setDescription(fakeProductDTO.getDescription());
        product.setId(fakeProductDTO.getId());

        product.setPrice(fakeProductDTO.getPrice());

        product.setImageLink(fakeProductDTO.getImageUrl());

        product.setCreatedAt(new Date());

        return product;
    }

}

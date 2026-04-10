package com.example.productcatalogservice.dtos;

import com.example.productcatalogservice.models.Product;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Setter
@Getter
public class CategoryDTO {
    private Long id;

    private String categoryName;

    private List<ProductDTO> products;

    private String description;
}

package com.example.productcatalogservice.dtos;

import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class ProductDTO {
    private Long id;
    private String title;
    private String description;
    private CategoryDTO categoryDto;
    private double price;
    private List<String> tags;
    private String imageLink;
}


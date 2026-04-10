package com.example.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Category extends BaseClass{
    private String categoryName;

    private List<Product> products;

    private String description;

}

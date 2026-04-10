package com.example.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Product extends BaseClass{
    private String title;
    private String description;
    private Category category;
    private double price;
    private List<String> tags;
    private String imageLink;
}

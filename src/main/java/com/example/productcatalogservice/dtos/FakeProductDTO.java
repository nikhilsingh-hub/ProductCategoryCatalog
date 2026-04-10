package com.example.productcatalogservice.dtos;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeProductDTO {
    private Long id;
    private String title;
    private double price;
    private String description;

    @JsonProperty("category")
    private String categories;

    @JsonProperty("image")
    private String imageUrl;
    private Rating rating;

    @Getter
    @Setter
    public static class Rating {
        private double rate;
        private int count;
    }
}

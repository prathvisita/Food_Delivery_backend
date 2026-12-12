package com.pksita.foodDelivery.Dtos;

import lombok.Data;

@Data
public class FoodRequestDto {

    private String name;
    private Double price;
    private String description;
    private int rating;
    private String category;
    private String imageUrl;
}

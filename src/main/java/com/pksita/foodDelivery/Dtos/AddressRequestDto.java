package com.pksita.foodDelivery.Dtos;

import com.pksita.foodDelivery.Model.Address;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressRequestDto {

    @NotBlank
    private String addressNumber;

    @NotBlank
    private String street;

    @NotBlank
    private String city;

    @NotBlank
    private String state;

    @NotBlank
    private String zip;

    @NotBlank
    private String country;
}

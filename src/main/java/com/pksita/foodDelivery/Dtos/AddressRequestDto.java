package com.pksita.foodDelivery.Dtos;

import com.pksita.foodDelivery.Model.Address;
import lombok.Data;

@Data
public class AddressRequestDto {

    private String addressNumber;

    private String street;

    private String city;

    private String state;

    private String zip;

    private String country;
}

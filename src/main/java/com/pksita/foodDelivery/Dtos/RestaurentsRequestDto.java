package com.pksita.foodDelivery.Dtos;

import com.pksita.foodDelivery.Model.Address;
import lombok.Data;

@Data
public class RestaurentsRequestDto {

    private String name;

    private AddressRequestDto address;

}

package com.pksita.foodDelivery.Dtos;

import com.pksita.foodDelivery.Enum.PaymentStatus;
import com.pksita.foodDelivery.Model.Address;
import com.pksita.foodDelivery.Model.CartItems;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Data
public class OrderRequestDto {

    private Long cartItemId;

    @NotBlank(message = "Payment type is required")
    private String paymentType;

    @Valid
    private AddressRequestDto Address;


    private List<CartItems> items=new ArrayList<>();

}

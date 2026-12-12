package com.pksita.foodDelivery.Dtos;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class OrderRequestDto {

  //  private String orderId;

    private LocalDate OrderDate;
    private LocalTime OrderTime;
    private String OrderStatus;
}

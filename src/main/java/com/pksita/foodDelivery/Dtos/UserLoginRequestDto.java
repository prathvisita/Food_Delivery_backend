package com.pksita.foodDelivery.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserLoginRequestDto {
    @NotNull
    private String username;
    @NotNull
    private String password;
}

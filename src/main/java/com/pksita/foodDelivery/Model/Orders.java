package com.pksita.foodDelivery.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pksita.foodDelivery.Enum.OrderStatus;
import com.pksita.foodDelivery.Enum.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;


import java.math.BigInteger;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String orderId;
    private LocalDate OrderDate;
    private LocalTime OrderTime;

    @Enumerated(EnumType.STRING)
    private OrderStatus OrderStatus;


    private String paymentType;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus;



    private Integer quantity;

    @OneToMany(mappedBy = "order", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("order")
    @Builder.Default
    private List<OrderItems> orderItems=new ArrayList<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties("orders")
    private Users user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "rest_id")
    @JsonIgnoreProperties("orders")
    private Restaurents restaurant;

    @OneToOne(mappedBy = "order", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("order")
    private Payments payment;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "address_id")
    @JsonIgnoreProperties("order")
    private Address address;

}

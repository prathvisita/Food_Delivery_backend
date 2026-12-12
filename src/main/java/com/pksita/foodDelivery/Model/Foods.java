package com.pksita.foodDelivery.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "foods")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Foods {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private Double price;
    private int rating;
    private String imageUrl;
    private String category;


    private boolean Available=true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="restaurant_id")
    @JsonIgnoreProperties("foods")
    private Restaurents restaurant;

    @OneToMany(mappedBy = "food",fetch = FetchType.LAZY,orphanRemoval = true,cascade = CascadeType.ALL)
    @JsonIgnoreProperties("food")
    @Builder.Default
    private List<CartItems> cartItems=new ArrayList<>();

}

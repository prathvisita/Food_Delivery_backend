package com.pksita.foodDelivery.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "addresses")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String addressNumber;

    private String street;

    private String city;

    private String state;

    private String zip;

    private String country;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnoreProperties("address")
    private Users user;

    @OneToOne(mappedBy = "address", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnoreProperties("address")
    private Restaurents restaurent;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JsonIgnoreProperties("address")
    private Orders order;

}

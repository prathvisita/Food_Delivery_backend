package com.pksita.foodDelivery.Model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.Hibernate;

import java.math.BigDecimal;
import java.util.*;

@Entity
@Table(name = "restaurants")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Restaurents {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(nullable = false)
    private String name;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name="address_id")
    @JsonIgnoreProperties("restaurent")
    private Address address;

    @Column(nullable = false)
    private Double ratings;

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY,cascade = CascadeType.ALL,orphanRemoval = true)
    @JsonIgnoreProperties("restaurant")
    @Builder.Default
    private Set<Foods> foods=new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) return false;
        Restaurents restaurents = (Restaurents) o;
        return id != null && Objects.equals(id, restaurents.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @OneToMany(mappedBy = "restaurant", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("restaurant")
    @Builder.Default
    private Set<Orders> orders=new HashSet<>();
}

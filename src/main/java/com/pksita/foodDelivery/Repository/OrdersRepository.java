package com.pksita.foodDelivery.Repository;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.pksita.foodDelivery.Model.Orders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Long> {
}
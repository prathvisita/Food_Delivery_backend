package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.Payments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PaymentsRepository extends JpaRepository<Payments, Long> {
    Optional<Payments> findByRazorpayOrderId(String razorpayOrderId);
}
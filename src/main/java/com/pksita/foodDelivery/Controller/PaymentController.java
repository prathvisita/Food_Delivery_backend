package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.PaymentVerifyDto;
import com.pksita.foodDelivery.Model.Payments;
import com.pksita.foodDelivery.Service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/verify")
    public ResponseEntity<Payments> verifyPayment(@Valid @RequestBody PaymentVerifyDto verifyDto) {
        return ResponseEntity.ok(paymentService.verifyPayment(verifyDto));
    }
}

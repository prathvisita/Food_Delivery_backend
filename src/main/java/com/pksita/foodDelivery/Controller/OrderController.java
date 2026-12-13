package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Dtos.OrderRequestDto;
import com.pksita.foodDelivery.Model.Orders;
import com.pksita.foodDelivery.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public ResponseEntity<List<Orders>> getOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PostMapping("/checkout")
    public ResponseEntity<Orders> placeOrder(@RequestBody OrderRequestDto  orderRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder( orderRequestDto));
    }

    @DeleteMapping("/{order-id}/cancel")
    public ResponseEntity<?> cancelOrder(@PathVariable Long orderId) {
        orderService.cancelOrder(orderId);
       return ResponseEntity.noContent().build();
    }

}

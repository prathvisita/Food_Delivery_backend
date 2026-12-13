package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Dtos.OrderRequestDto;
import com.pksita.foodDelivery.Model.Orders;
import com.pksita.foodDelivery.Service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @GetMapping
    public List<Orders> getOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping("/checkout")
    public Orders placeOrder(@RequestBody OrderRequestDto  orderRequestDto) {
        return orderService.createOrder( orderRequestDto);
    }

    @DeleteMapping("/{order-id}/cancel")
    public Orders cancelOrder(@PathVariable Long orderId) {
       return orderService.cancelOrder(orderId);
    }

}

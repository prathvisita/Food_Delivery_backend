package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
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

    @GetMapping("/{username}")
    public List<Orders> getOrders(@PathVariable String username) {
        return orderService.getAllOrders(username);
    }

    @PostMapping("/{foodId}")
    public Orders addOrder(@PathVariable Long foodId, @RequestBody AddressRequestDto addressRequestDto) {
        return orderService.createOrder( foodId, addressRequestDto);
    }

    @DeleteMapping("/{order-id}/cancel")
    public Orders deleteOrder(@PathVariable Long orderId) {
       return orderService.cancelOrder(orderId);
    }

}

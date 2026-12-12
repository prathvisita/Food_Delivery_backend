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

    @PostMapping("/{username}/{foodId}")
    public Orders addOrder(@PathVariable String username,@PathVariable Long foodId, @RequestBody AddressRequestDto addressRequestDto) {
        return orderService.createOrder(username, foodId, addressRequestDto);
    }

    @DeleteMapping("/{order-id}/cancel")
    public Orders deleteOrder(@PathVariable Long orderId) {
       return orderService.cancelOrder(orderId);
    }

}

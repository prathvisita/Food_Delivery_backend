package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Model.CartItems;
import com.pksita.foodDelivery.Service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/carts")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;


    @GetMapping
    public List<CartItems> getCartItems() {
        return cartService.getCartItems();
    }

    @PostMapping("/food-id/{id}")
    public ResponseEntity<CartItems> createCartItem(@PathVariable Long id) {
        return ResponseEntity.ok(cartService.createCartItem(id));
    }

    @DeleteMapping("/cart-item/{id}")
    public ResponseEntity<?>removeCartItem(@PathVariable Long id) {
        cartService.deleteCartItem(id);
        return ResponseEntity.noContent().build();
    }
}

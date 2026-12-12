package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Model.Cart;
import com.pksita.foodDelivery.Model.CartItems;
import com.pksita.foodDelivery.Model.Foods;
import com.pksita.foodDelivery.Model.Users;
import com.pksita.foodDelivery.Repository.CartItemsRepository;
import com.pksita.foodDelivery.Repository.CartRepository;
import com.pksita.foodDelivery.Repository.FoodsRepository;
import com.pksita.foodDelivery.Repository.UsersRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final UsersRepository userRepository;
    private final FoodsRepository foodsRepository;
    private final CartItemsRepository cartItemsRepository;

    @Transactional
    public List<CartItems> getCartItems() {
        Users user=userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(() -> new RuntimeException("User not found"));
        return user.getCart().getItems();
    }

    @Transactional
    public CartItems createCartItem(Long foodId) {
        Users user=userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(() -> new RuntimeException("User not found"));
        Cart cart=user.getCart();
        Foods food=foodsRepository.findById(foodId).orElseThrow(() -> new RuntimeException("Food not found"));
        CartItems isExixts=cartItemsRepository.findByCart_IdAndFood_Id(cart.getId(),foodId).orElseGet(() ->cartItemsRepository.save(CartItems.builder()
                .food(food)
                .cart(cart)
                .quantity(0)
                .build()));
            isExixts.setQuantity(isExixts.getQuantity()+1);
            if(!cart.getItems().contains(isExixts)) {
                cart.getItems().add(isExixts);
            }
            if(!food.getCartItems().contains(isExixts)) {
                food.getCartItems().add(isExixts);
            }
            return isExixts;
    }

    @Transactional
    public void deleteCartItem(Long cartItemId) {
        CartItems item=cartItemsRepository.findById(cartItemId).orElseThrow(() -> new RuntimeException("CartItem not found"));
        Cart cart=item.getCart();
        Foods food=item.getFood();
        if(item.getQuantity()>1){
            item.setQuantity(item.getQuantity()-1);
        }else {
                cart.getItems().remove(item);
                food.getCartItems().remove(item);
        }
    }

}

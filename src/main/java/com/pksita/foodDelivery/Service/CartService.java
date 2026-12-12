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
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CartService {
    private final CartRepository cartRepository;
    private final UsersRepository userRepository;
    private final FoodsRepository foodsRepository;
    private final CartItemsRepository cartItemsRepository;

    public List<CartItems> getCartItems(Long userId) {
        Users user=userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        return user.getCart().getItems();
    }

    @Transactional
    public CartItems createCartItem(Long userId,Long foodId) {
        Users user=userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Cart cart=user.getCart();
        Foods food=foodsRepository.findById(foodId).orElseThrow(() -> new RuntimeException("Food not found"));
        CartItems isExixts=cartItemsRepository.findByCartIdAndFoodId(cart.getId(),foodId).orElseGet(() ->cartItemsRepository.save(CartItems.builder()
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
            cartItemsRepository.save(isExixts);
            return isExixts;
    }

    @Transactional
    public void deleteCartItem(Long userId,Long foodId) {
        Users user=userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        Cart cart=user.getCart();
        Foods food=foodsRepository.findById(foodId).orElseThrow(() -> new RuntimeException("Food not found"));
        CartItems item=cartItemsRepository.findByCartIdAndFoodId(cart.getId(), foodId).orElseThrow(() -> new RuntimeException("Item not found"));
        if(item.getQuantity()>1){
            item.setQuantity(item.getQuantity()-1);
            cartItemsRepository.save(item);
        }else {
                cart.getItems().remove(item);
            cartItemsRepository.delete(item);
        }
    }

}

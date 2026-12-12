package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.CartItems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartItemsRepository extends JpaRepository<CartItems, Long> {
    Optional<CartItems> findByCartIdAndFoodId(Long cartId, Long foodId);
}
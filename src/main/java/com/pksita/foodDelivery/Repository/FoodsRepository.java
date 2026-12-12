package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.Foods;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.Set;


@Repository
public interface FoodsRepository extends JpaRepository<Foods, Long> {

    boolean existsByNameAndRestaurantId(String name,Long restId);
    Optional<Foods> findFoodsByNameAndRestaurantId(String name, Long restId);
    Set<Foods> findFoodsByRestaurantId(Long restId);
}
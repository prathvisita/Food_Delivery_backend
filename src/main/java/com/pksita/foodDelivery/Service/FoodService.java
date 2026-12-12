package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.FoodRequestDto;
import com.pksita.foodDelivery.Dtos.RestaurentsRequestDto;
import com.pksita.foodDelivery.Model.Foods;
import com.pksita.foodDelivery.Model.Restaurents;
import com.pksita.foodDelivery.Repository.FoodsRepository;
import com.pksita.foodDelivery.Repository.RestaurentsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class FoodService {
    private final FoodsRepository foodsRepository;
    private final RestaurentsRepository restaurentsRepository;

    public List<Foods> getAllFoods() {
        return foodsRepository.findAll();
    }

    @Transactional
    public Set<Foods> getAllFoodsByRestaurantId(Long restaurantId) {
        Restaurents restaurents = restaurentsRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("Restaurent not found"));
        return restaurents.getFoods() ;
   }

    @Transactional
    public Foods saveFoods(FoodRequestDto foods, Long restaurantId) {
        if(foodsRepository.existsByNameAndRestaurantId(foods.getName(),restaurantId)) {
            throw new RuntimeException("Food already exists");
        }

        Restaurents restaurents =restaurentsRepository.findById(restaurantId).orElseThrow(() -> new RuntimeException("Restaurent not found"));

        Foods food=Foods.builder()
                .name(foods.getName())
                .price(foods.getPrice())
                .description(foods.getDescription())
                .category(foods.getCategory())
                .imageUrl(foods.getImageUrl())
                .rating(foods.getRating())
                .Available(true)
                .build();

        food.setRestaurant(restaurents);
        restaurents.getFoods().add(food);

        foodsRepository.save(food);
        return food;
    }

    @Transactional
    public void deleteFoods(Long id, Long restaurantId) {
        Foods food=foodsRepository.findById(id).orElseThrow(()-> new RuntimeException("Food not fount"));
       if(!food.getRestaurant().getId().equals(restaurantId)) {
           throw new RuntimeException("Restaurent not found");
       }
        food.setAvailable(false);
    }

    @Transactional
    public Foods updateFoods(FoodRequestDto foods,Long id) {
        Foods food=foodsRepository.findById(id).orElseThrow(()-> new RuntimeException("Food not fount"));
        Restaurents restaurents=food.getRestaurant();
        food.setName(foods.getName());
        food.setPrice(foods.getPrice());
        food.setDescription(foods.getDescription());
        food.setCategory(foods.getCategory());
        food.setImageUrl(foods.getImageUrl());
        food.setRestaurant(restaurents);
        Foods foods1=restaurents.getFoods().stream().filter(fooditem->fooditem.getId().equals(food.getId())).findFirst().orElse(null);
        if(foods1==null) {
          restaurents.getFoods().add(food);
        }else {
          foods1.setName(food.getName());
          foods1.setPrice(food.getPrice());
          foods1.setDescription(food.getDescription());
          foods1.setCategory(food.getCategory());
          foods1.setImageUrl(food.getImageUrl());
        }
        foodsRepository.save(food);
        return food;
    }
}

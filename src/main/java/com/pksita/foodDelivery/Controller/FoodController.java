package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.FoodRequestDto;
import com.pksita.foodDelivery.Model.Foods;
import com.pksita.foodDelivery.Service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/api/v1/Foods")
@RequiredArgsConstructor
public class FoodController {
    private final FoodService foodService;

    @GetMapping
    public ResponseEntity<List<Foods>> getFoods(){
        return ResponseEntity.ok().body(foodService.getAllFoods());
    }

    @GetMapping("/rest-id/{id}")
    public ResponseEntity<Set<Foods>> getFoodsByRestaurantId(@PathVariable Long id){
        return ResponseEntity.ok(foodService.getAllFoodsByRestaurantId(id));
    }

    @PostMapping("/rest-id/{id}")
    public ResponseEntity<Foods> saveFood(@RequestBody FoodRequestDto foods, @PathVariable Long id){
        return ResponseEntity.status(HttpStatus.CREATED).body(foodService.saveFoods(foods, id));
    }


    @DeleteMapping("/food-id/{id}/rest-id/{restId}")
    public ResponseEntity<?> deleteFood(@PathVariable Long id, @PathVariable Long restId){
        foodService.deleteFoods(id,restId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/food-id/{id}")
    public ResponseEntity<Foods> updateFood(@RequestBody FoodRequestDto foodRequestDto,@PathVariable Long id){
        return ResponseEntity.ok(foodService.updateFoods(foodRequestDto,id));
    }

}

package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Dtos.FoodRequestDto;
import com.pksita.foodDelivery.Dtos.RestaurentsRequestDto;
import com.pksita.foodDelivery.Model.Foods;
import com.pksita.foodDelivery.Model.Restaurents;
import com.pksita.foodDelivery.Service.RestaurentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/restaurents")
public class RestaurentController {

    private final RestaurentService restaurentService;

    @GetMapping
    public ResponseEntity<List<Restaurents>> findAll() {
        return ResponseEntity.ok(restaurentService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Restaurents> getAllRestaurents(Long id) {
        return ResponseEntity.ok(restaurentService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Restaurents>addRestaurents(@RequestBody RestaurentsRequestDto restaurents){
        return ResponseEntity.status(HttpStatus.CREATED).body(restaurentService.addRestaurent(restaurents));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRestaurents(@PathVariable Long id){
        restaurentService.deleteByRestaurentsId(id);
        return ResponseEntity.noContent().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Restaurents>updateAdress(@RequestBody AddressRequestDto addressRequestDtoRequestDto , @PathVariable Long id){
        return ResponseEntity.ok(restaurentService.updateRestaurentAddress(addressRequestDtoRequestDto,id));
    }

}

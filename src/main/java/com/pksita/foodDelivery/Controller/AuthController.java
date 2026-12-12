package com.pksita.foodDelivery.Controller;

import com.pksita.foodDelivery.Dtos.UserLoginRequestDto;
import com.pksita.foodDelivery.Dtos.UserRequestDto;
import com.pksita.foodDelivery.Model.Users;
import com.pksita.foodDelivery.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

//     @GetMapping
//     public List<Users> getAll(){
//        return userService.getAll();
//     }

     @GetMapping
     public String get (){
         return "Hello World";
     }

    @PostMapping("/register")
    public ResponseEntity<Users>registerUser(@RequestBody @Valid UserRequestDto user){
        System.out.println("REGISTER API CALLED");
        Users savedUser = userService.register(user);
        System.out.println("SAVED USER ID: " + savedUser.getId());
        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<String>loginUser(@RequestBody UserLoginRequestDto user){
        return ResponseEntity.ok(userService.login(user));
    }


}

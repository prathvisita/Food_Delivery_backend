package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.UserLoginRequestDto;
import com.pksita.foodDelivery.Dtos.UserRequestDto;
import com.pksita.foodDelivery.Model.Cart;
import com.pksita.foodDelivery.Model.Users;
import com.pksita.foodDelivery.Repository.UsersRepository;
import com.pksita.foodDelivery.Security.JwtService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public List<Users> getAll(){
        return usersRepository.findAll();
    }

    @Transactional
    public Users register(UserRequestDto userRequestDto){
        System.out.println("REGISTER SERVICE CALLED");
        Cart cart = new Cart();
        if(usersRepository.existsByUsername(userRequestDto.getUsername())){
            throw new UsernameNotFoundException("User already registered");
        }

        Users users =Users.builder()
                .firstName(userRequestDto.getFirstName())
                .lastName(userRequestDto.getLastName())
                .email(userRequestDto.getEmail())
                .username(userRequestDto.getUsername())
                .password(bCryptPasswordEncoder.encode(userRequestDto.getPassword()))
                .cart(cart)
                .birthDate(userRequestDto.getBirthDate())
                .build();
        cart.setUser(users);
        return usersRepository.save(users);
    }

    public String login(UserLoginRequestDto user){
        Users users=Users.builder()
                .username(user.getUsername())
                .password(bCryptPasswordEncoder.encode(user.getPassword()))
                .build();
        Authentication auth=authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
      if(  auth.isAuthenticated()) return jwtService.getToken(users);
      return "Enter Valid Credentials";
    }
}

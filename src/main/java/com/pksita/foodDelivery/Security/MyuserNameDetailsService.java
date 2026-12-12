package com.pksita.foodDelivery.Security;

import com.pksita.foodDelivery.Model.Users;
import com.pksita.foodDelivery.Repository.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class MyuserNameDetailsService implements UserDetailsService {
    private final UsersRepository usersRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users  user=usersRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException(username));
        if(user==null){
             throw new RuntimeException("User not found");
        }
        return new UserPrinciPal(user);
    }
}

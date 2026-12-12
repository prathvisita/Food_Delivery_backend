package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.Address;
import com.pksita.foodDelivery.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsersRepository extends JpaRepository<Users, Long> {
    Optional<Users> findByUsername(String username);

    boolean existsByUsername(String username);
//
//    Optional<Users> findByEmail(String email);
//
//    Optional<Address> findAddressesByAddressNumber(String addressNumber);

   // Optional<Address> findByUsernameAndAddresses_AddressNumber(String username, String addressNumber);
    Optional<Users> findByUsernameAndAddresses_AddressNumber(
            String username, String addressNumber);
}
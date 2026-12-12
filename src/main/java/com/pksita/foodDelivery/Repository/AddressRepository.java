package com.pksita.foodDelivery.Repository;

import com.pksita.foodDelivery.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AddressRepository extends JpaRepository<Address, Long> {
    boolean existsByAddressNumber(String addressNumber);
    boolean existsByAddressNumberAndUser_Id(String addressNumber, Long userId);
    boolean existsByIdAndUser_Id(Long Id, Long userId);

    Optional<Address> findByAddressNumber(String addressNumber);
     Optional<Address> findByAddressNumberAndUser_Username( String addressNumber,String username);
}
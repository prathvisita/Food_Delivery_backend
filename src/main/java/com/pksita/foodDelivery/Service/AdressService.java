package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Model.Address;
import com.pksita.foodDelivery.Model.Users;
import com.pksita.foodDelivery.Repository.AddressRepository;
import com.pksita.foodDelivery.Repository.UsersRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdressService {

    private final AddressRepository addressRepository;
    private final UsersRepository userRepository;

    public List<Address> findAll() {
        return addressRepository.findAll();
    }

    public Address findById(Long id) {
        return addressRepository.findById(id).orElseThrow(() -> new RuntimeException("Address not found"));
    }

    @Transactional
    public Address save(AddressRequestDto address,Long id) {
        if(addressRepository.existsByAddressNumberAndUser_Id(address.getAddressNumber(),id)){
            throw new RuntimeException("Address  already exists");
        }
        Users user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        Address address1=Address.builder()
                .addressNumber(address.getAddressNumber())
                .city(address.getCity())
                .country(address.getCountry())
                .zip(address.getZip())
                .street(address.getStreet())
                .user(user)
                .build();
        user.getAddresses().add(address1);
      return addressRepository.save(address1);
    }

    @Transactional
    public void delete(Long adressId,Long userId) {
        Address address = addressRepository.findById(adressId).orElseThrow(() -> new RuntimeException("Address not found"));
        if(address.getUser()==null&&!address.getUser().getId().equals(userId)){
            throw new RuntimeException("User not found");
        }
        Users user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
        user.getAddresses().remove(address);
        addressRepository.delete(address);
    }


}

package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Dtos.RestaurentsRequestDto;
import com.pksita.foodDelivery.Model.Address;
import com.pksita.foodDelivery.Model.Foods;
import com.pksita.foodDelivery.Model.Restaurents;
import com.pksita.foodDelivery.Repository.AddressRepository;
import com.pksita.foodDelivery.Repository.FoodsRepository;
import com.pksita.foodDelivery.Repository.RestaurentsRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurentService {
    private final RestaurentsRepository restaurentsRepository;
    private final AddressRepository addressRepository;
    private final FoodsRepository foodsRepository;

    public List<Restaurents> findAll() {
        return restaurentsRepository.findAll();
    }

    @Transactional
    public Restaurents addRestaurent(RestaurentsRequestDto restaurent) {
        AddressRequestDto address=restaurent.getAddress();
        if(restaurentsRepository.existsByNameAndAddress_AddressNumber(restaurent.getName(), address.getAddressNumber())){
            throw new RuntimeException("Restaurent already exists");
        }
        Restaurents restaurents =Restaurents.builder()
                .name(restaurent.getName())
                .ratings(0.00)
                .build();
        Address address1=Address.builder()
                .addressNumber(address.getAddressNumber())
                .city(address.getCity())
                .country(address.getCountry())
                .street(address.getStreet())
                .zip(address.getZip())
                .state(address.getState())
                .build();
        restaurents.setAddress(address1);
        address1.setRestaurent(restaurents);
        return restaurentsRepository.save(restaurents);
    }


    @Transactional
    public void deleteByRestaurentsId(Long restaurentsId) {
        Restaurents restaurents = restaurentsRepository.findById(restaurentsId).orElseThrow (()-> new RuntimeException("Restaurents with id " + restaurentsId + " not found"));
        restaurents.getFoods().clear();

        restaurentsRepository.delete(restaurents);
    }

    public Restaurents findById(Long restaurentsId) {
        Restaurents restaurents=restaurentsRepository.findById(restaurentsId).orElseThrow(() -> new RuntimeException("Restaurents with id " + restaurentsId + " not found"));
        return restaurents;
    }

    @Transactional
    public Restaurents updateRestaurent(RestaurentsRequestDto restaurentsRequestDto,Long restaurentsId) {
        if(restaurentsRepository.existsByName(restaurentsRequestDto.getName())) {
            throw new RuntimeException("Restaurents with name " + restaurentsRequestDto.getName() + " already exists");
        }
        Restaurents restaurent=findById(restaurentsId);
        restaurent.setName(restaurentsRequestDto.getName());
        for(Foods foods: restaurent.getFoods()){
            foods.setRestaurant(restaurent);
        }
        return restaurentsRepository.save(restaurent);
    }

    @Transactional
    public Restaurents updateRestaurentAddress(AddressRequestDto addressRequestDto, Long restaurentsId) {
        Restaurents restaurent=findById(restaurentsId);
            Address address=addressRepository.findByAddressNumber(addressRequestDto.getAddressNumber()).orElseGet(() ->addressRepository.save(Address.builder()
                    .addressNumber(addressRequestDto.getAddressNumber())
                    .street(addressRequestDto.getStreet())
                    .city(addressRequestDto.getCity())
                    .zip(addressRequestDto.getZip())
                    .country(addressRequestDto.getCountry())
                    .state(addressRequestDto.getState())
                    .build()));
            if(address.getRestaurent()!=null&&address.getRestaurent()!=restaurent){
                throw  new RuntimeException("Address already exists");
            }
            Address oldAddress=restaurent.getAddress();
            if(oldAddress!=address){
                oldAddress.setRestaurent(null);
            }
            restaurent.setAddress(address);
            address.setRestaurent(restaurent);
        return restaurentsRepository.save(restaurent);
    }

}

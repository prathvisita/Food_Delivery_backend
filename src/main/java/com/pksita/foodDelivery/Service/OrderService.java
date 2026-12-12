package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Enum.OrderStatus;
import com.pksita.foodDelivery.Exceptions.UserNotFoundException;
import com.pksita.foodDelivery.Model.*;
import com.pksita.foodDelivery.Repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderItemsRepository orderItemsRepository;
    private final OrdersRepository ordersRepository;
    private final UsersRepository usersRepository;
    private final FoodsRepository foodsRepository;
    private final AddressRepository addressRepository;

    public List<Orders>getAllOrders(String username) {
        Users user =usersRepository.findByUsername(username).orElseThrow(() -> new UserNotFoundException("user with user name"+username+" not found"));
        return user.getOrders();
    }


    @Transactional
    public Orders createOrder( Long foodId, AddressRequestDto addressRequestDto) {
        Users user =usersRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(() -> new UserNotFoundException("user with user name not found"));
        Foods food=foodsRepository.findById(foodId).orElseThrow(() -> new RuntimeException("food with id "+foodId+" not found"));

        Address address=addressRepository.findByAddressNumberAndUser_Username(addressRequestDto.getAddressNumber(), user.getUsername()).orElseGet(()-> addressRepository.save(Address.builder()
                .addressNumber(addressRequestDto.getAddressNumber())
                .street(addressRequestDto.getStreet())
                .city(addressRequestDto.getCity())
                .country(addressRequestDto.getCountry())
                .zip(addressRequestDto.getZip())
                .state(addressRequestDto.getState())
                .user(user)
                .build()));



        OrderItems item=OrderItems.builder()
                .food(food)
                .quantity(1)
                .build();
        orderItemsRepository.save(item);

        Orders order=Orders.builder()
                .user(user)
                .orderId("123")
                .OrderDate(LocalDate.now())
                .OrderTime(LocalTime.now())
                .OrderStatus(OrderStatus.placed)
                .address(address)
                .build();


        Restaurents restaurents=food.getRestaurant();

        if(restaurents!=null){
            order.setRestaurant(restaurents);
        }

        address.setOrder(order);
        user.getOrders().add(order);
        user.getAddresses().add(address);
        order.getOrderItems().add(item);

      return  ordersRepository.save(order);
    }

    @Transactional
    public Orders cancelOrder(Long orderId){
        Orders orders = ordersRepository.findById(orderId).orElseThrow(() -> new RuntimeException("order with id "+orderId+" not found"));
        orders.setOrderStatus(OrderStatus.cancelled);
        return orders;
    }

}

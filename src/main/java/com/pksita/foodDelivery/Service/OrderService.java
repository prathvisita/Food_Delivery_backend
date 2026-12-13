package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.AddressRequestDto;
import com.pksita.foodDelivery.Dtos.OrderRequestDto;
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
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderItemsRepository orderItemsRepository;
    private final OrdersRepository ordersRepository;
    private final UsersRepository usersRepository;
    private final AddressRepository addressRepository;
    private final CartItemsRepository cartItemsRepository;
    private final PaymentService paymentService;

    public List<Orders>getAllOrders() {
        Users user =usersRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(() -> new UserNotFoundException("user with user name not found"));
        return user.getOrders();
    }


    @Transactional
    public Orders createOrder( OrderRequestDto orderRequestDto) {
        Users user =usersRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(() -> new UserNotFoundException("user with user name not found"));
        CartItems cart=cartItemsRepository.findById(orderRequestDto.getCartItemId()).orElseThrow(() -> new RuntimeException("CartItems not found"));

        if(!cart.getCart().getId().equals(user.getCart().getId())) throw new RuntimeException("item Not belongs to user");

        AddressRequestDto addressRequestDto = orderRequestDto.getAddress();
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
                .food(cart.getFood())
                .quantity(cart.getQuantity())
                .build();


        Orders order=Orders.builder()
                .user(user)
                .orderId("ORD-" + UUID.randomUUID().toString().substring(0, 8))
                .OrderDate(LocalDate.now())
                .OrderTime(LocalTime.now())
                .OrderStatus(OrderStatus.payment_Pending)
                .address(address)
                .paymentType(orderRequestDto.getPaymentType())
                .build();
        item.setOrder(order);
        ordersRepository.save(order);
        orderItemsRepository.save(item);

        user.getCart().getItems().remove(cart);

        Foods food=cart.getFood();

        Restaurents restaurents=food.getRestaurant();

        if(restaurents!=null){
            order.setRestaurant(restaurents);
            restaurents.getOrders().add(order);
        }

        food.getCartItems().remove(cart);
        address.setOrder(order);
        user.getOrders().add(order);
        user.getAddresses().add(address);
        order.getOrderItems().add(item);

        Double amount=food.getPrice()*cart.getQuantity();
        paymentService.createPayment(order,amount,orderRequestDto.getPaymentType());


      return  order;
    }


    @Transactional
    public Orders cancelOrder(Long orderId){
        Orders orders = ordersRepository.findById(orderId).orElseThrow(() -> new RuntimeException("order with id "+orderId+" not found"));
        orders.setOrderStatus(OrderStatus.cancelled);
        return orders;
    }

}

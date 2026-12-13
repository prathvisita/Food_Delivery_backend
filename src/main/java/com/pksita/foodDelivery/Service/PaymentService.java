package com.pksita.foodDelivery.Service;

import com.pksita.foodDelivery.Dtos.PaymentVerifyDto;
import com.pksita.foodDelivery.Enum.OrderStatus;
import com.pksita.foodDelivery.Enum.PaymentStatus;
import com.pksita.foodDelivery.Model.Orders;
import com.pksita.foodDelivery.Model.Payments;
import com.pksita.foodDelivery.Repository.PaymentsRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.razorpay.Utils;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentsRepository paymentsRepository;

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    @Transactional
    public Payments createPayment(Orders order, Double amount, String paymentType) {
        if ("COD".equalsIgnoreCase(paymentType)) {
            Payments codPayment = Payments.builder()
                    .order(order)
                    .amount(amount)
                    .currency("INR")
                    .paymentType("COD")
                    .paymentStatus(PaymentStatus.paymentPending)
                    .paymentDate(LocalDate.now())
                    .paymentTime(LocalTime.now())
                    .build();
            order.setPayment(codPayment);
            return paymentsRepository.save(codPayment);
        }

        try {
            RazorpayClient razorpay = new RazorpayClient(keyId, keySecret);

            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", Math.round(amount * 100)); // Razorpay expects paise
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", order.getOrderId());

            Order razorpayOrder = razorpay.orders.create(orderRequest);

            Payments onlinePayment = Payments.builder()
                    .order(order)
                    .amount(amount)
                    .currency("INR")
                    .paymentType(paymentType)
                    .paymentStatus(PaymentStatus.paymentPending)
                    .razorpayOrderId(razorpayOrder.get("id"))
                    .paymentDate(LocalDate.now())
                    .paymentTime(LocalTime.now())
                    .build();

            order.setPayment(onlinePayment);
            return paymentsRepository.save(onlinePayment);

        } catch (RazorpayException e) {
            throw new RuntimeException("Failed to create Razorpay order: " + e.getMessage());
        }
    }

    @Transactional
    public Payments verifyPayment(PaymentVerifyDto verifyDto) {
        Payments payment = paymentsRepository.findByRazorpayOrderId(verifyDto.getRazorpayOrderId())
                .orElseThrow(() -> new RuntimeException("Payment record not found"));

        try {
            JSONObject options = new JSONObject();
            options.put("razorpay_order_id", verifyDto.getRazorpayOrderId());
            options.put("razorpay_payment_id", verifyDto.getRazorpayPaymentId());
            options.put("razorpay_signature", verifyDto.getRazorpaySignature());

            boolean isValid = Utils.verifyPaymentSignature(options, keySecret);

            if (!isValid) {
                payment.setPaymentStatus(PaymentStatus.paymentFailed);
                throw new RuntimeException("Invalid payment signature");
            }

            // Dirty checking automatically updates both Payments and Orders on commit
            payment.setPaymentStatus(PaymentStatus.Success);
            payment.setRazorpayPaymentId(verifyDto.getRazorpayPaymentId());
            payment.setPaymentDate(LocalDate.now());
            payment.setPaymentTime(LocalTime.now());
            payment.getOrder().setOrderStatus(OrderStatus.placed);

            return payment;

        } catch (RazorpayException e) {
            throw new RuntimeException("Payment verification error: " + e.getMessage());
        }
    }
}

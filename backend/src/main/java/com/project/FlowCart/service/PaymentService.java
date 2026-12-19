package com.project.FlowCart.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.project.FlowCart.dto.PaymentRequest;
import com.project.FlowCart.entity.Order;
import com.project.FlowCart.entity.Payment;
import com.project.FlowCart.repository.OrderRepository;
import com.project.FlowCart.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepo;
    private final OrderRepository orderRepo;

    public PaymentService(
            PaymentRepository paymentRepo,
            OrderRepository orderRepo) {
        this.paymentRepo = paymentRepo;
        this.orderRepo = orderRepo;
    }
    
    
    public Payment makePayment(PaymentRequest request) {

    // Payment method validation
    if (request.getPaymentMethod() == null ||
        !List.of("UPI", "CARD", "NET_BANKING", "COD")
            .contains(request.getPaymentMethod().trim().toUpperCase())) {

        throw new RuntimeException("Invalid payment method");
    }

    Order order = orderRepo.findById(request.getOrderId())
            .orElseThrow(() -> new RuntimeException("Order not found"));

    // Continue with your existing payment logic...
    
    // 3. Create payment
    Payment payment = new Payment();
    
    payment.setOrder(order);
    payment.setAmount(order.getTotalAmount());
    payment.setPaymentMethod(request.getPaymentMethod());
    payment.setPaymentStatus("SUCCESS");
    payment.setTransactionId(UUID.randomUUID().toString());
    payment.setCreatedAt(LocalDateTime.now());
    
    // 4. Update order status
    order.setStatus("PAID");
    orderRepo.save(order);
    
    // 5. Save payment
    return paymentRepo.save(payment);
}

    public Payment getPaymentById(Long id) {
        return paymentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment getPaymentByOrderId(Long orderId) {
        return paymentRepo.findByOrder_Id(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
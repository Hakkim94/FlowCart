package com.project.FlowCart.repository;


import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.project.FlowCart.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByOrder_Id(Long orderId);

}
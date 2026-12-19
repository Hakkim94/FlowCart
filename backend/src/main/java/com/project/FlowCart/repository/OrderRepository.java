package com.project.FlowCart.repository;

import java.util.List;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.FlowCart.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
   	Optional<Order> findByReferenceId(String referenceId);

	List<Order> findByUser_UserId(Long userId);
}

package com.project.FlowCart.service;

import java.util.UUID;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.FlowCart.dto.CreateOrderRequest;
import com.project.FlowCart.dto.OrderCreated;
import com.project.FlowCart.dto.OrderItemDto;
import com.project.FlowCart.entity.Order;
import com.project.FlowCart.entity.OrderItem;
import com.project.FlowCart.entity.Product;
import com.project.FlowCart.entity.User;
import com.project.FlowCart.repository.OrderRepository;
import com.project.FlowCart.repository.ProductRepository;
import com.project.FlowCart.repository.UserRepository;

@Service
public class OrderService {
	
	

	private ProductRepository prodRepo;
	private OrderRepository orderRepo;
	private UserRepository userRepo;
	
	public OrderService(ProductRepository prodRepo ,OrderRepository orderRepo , UserRepository userRepo){
		this.orderRepo = orderRepo;
		this.prodRepo = prodRepo;
		this.userRepo = userRepo;
	}

	public OrderCreated createOrder(CreateOrderRequest orderRequest, Long userId){
		User user = userRepo.findById(userId)
        .orElseThrow(() -> new RuntimeException("User not found"));
		Order order = new Order();
		order.setUser(user);
		order.setStatus("PENDING");
		double totalItemsAmount = 0;
	
		
		for(OrderItemDto item: orderRequest.getOrderItems()) {
			Product product = prodRepo.findById(item.getProductId())
				.orElseThrow(() -> new RuntimeException("Product not found"));

			OrderItem orderItem = new OrderItem();

			orderItem.setProduct(product);
			orderItem.setName(product.getProductName());
			orderItem.setPrice(product.getPrice());
			orderItem.setQuantity(item.getQuantity());

			totalItemsAmount += product.getPrice() * item.getQuantity();

			order.getOrderItems().add(orderItem);
			
		}
		
		order.setTotalItemsAmount(totalItemsAmount);
		double totalAmount = 0;
		double taxAmount = 10;
		totalAmount = totalItemsAmount  + taxAmount;
		order.setTotalAmount(totalAmount);
		order.setTaxAmount(taxAmount);
		String refId = UUID.randomUUID().toString();
		order.setReferenceId(refId);
		orderRepo.save(order);
		return new OrderCreated(refId);
		
	}

	public List<Order> getOrdersByUser(Long userId) {
    return orderRepo.findByUser_UserId(userId);
}

	public Order getOrder(String referenceId) {
		// TODO Auto-generated method stub
		return orderRepo.findByReferenceId(referenceId).orElseThrow(() -> new RuntimeException("No order found with Ref Id"));
	}
}
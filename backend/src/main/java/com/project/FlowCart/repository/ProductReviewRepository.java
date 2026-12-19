package com.project.FlowCart.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.FlowCart.dto.ProductReviewDto;
import com.project.FlowCart.entity.Product;
import com.project.FlowCart.entity.ProductReview;

public interface ProductReviewRepository  extends JpaRepository<ProductReview, Long>{
	
}
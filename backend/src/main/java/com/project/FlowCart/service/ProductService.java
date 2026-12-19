package com.project.FlowCart.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.project.FlowCart.dto.ProductDto;
import com.project.FlowCart.dto.ProductImageDto;
import com.project.FlowCart.dto.ProductReviewDto;
import com.project.FlowCart.entity.Product;
import com.project.FlowCart.entity.ProductReview;
import com.project.FlowCart.repository.ProductRepository;
import com.project.FlowCart.repository.ProductReviewRepository;
import com.project.FlowCart.ProductSpec;

@Service
public class ProductService {
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private ProductReviewRepository productReviewRepository;
	
	public Map<String, Object> getAllProducts(int page, int size) {
		Pageable pageable = PageRequest.of(page, size);
		Page<Product> products = productRepository.findAll(pageable);
		List<ProductDto> productDtos = products.stream().map( this::convertToDto ).collect(Collectors.toList());
		Map <String, Object> response = new HashMap();
		response.put("products", productDtos);
		response.put("totalProducts", products.getTotalElements());
		
		return response;
	}
	
	public ProductDto convertToDto(Product product) {
		ProductDto dto = new ProductDto();
		dto.setId(product.getProductId());
		dto.setName(product.getProductName());
		dto.setPrice(product.getPrice());
		dto.setDescription(product.getDescription());
		dto.setRatings(product.getRatings());
		dto.setCategory(product.getCategory());
		dto.setSeller(product.getSeller());
		dto.setStock(product.getStock());
		dto.setNumOfReviews(product.getNumsOfReviews());
		
		List<ProductReviewDto>  reviewDtos = product.getReviews().stream().map(review -> {
			ProductReviewDto reviewDto = new ProductReviewDto();
			reviewDto.setProductId(review.getId());
			reviewDto.setComment(review.getComment());
			reviewDto.setRating(review.getRating());
			return reviewDto;
		}).collect(Collectors.toList());
		
		dto.setReviews(reviewDtos);
		
		List<ProductImageDto>  imageDtos = product.getImages().stream().map(image -> {
			ProductImageDto imageDto = new ProductImageDto(image.getPublicId());
			return imageDto;
		}).collect(Collectors.toList());
		
		dto.setImages(imageDtos);
		return dto;
	}
	
	public Product getProductById(Long id) {
		return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Product not found with the id "+id));
	}
	
	public List<Product> searchProducts(String  category, Double minPrice, Double maxPrice, String keyword, Double ratings) {
		Specification<Product> spec = Specification.where(ProductSpec.hasCategory(category))
				.and(ProductSpec.hasPriceFilter(minPrice, maxPrice))
				.and(ProductSpec.hasNameAndDescriptionMatch(keyword))
				.and(ProductSpec.hasRatings(ratings))
				;
		
		return productRepository.findAll(spec);
	}

	public void addReview(ProductReviewDto reviewDto) {
		// TODO Auto-generated method stub
		Product product  = productRepository.findById(reviewDto.getProductId()).orElseThrow( () -> new RuntimeException("Product not found!") ) ;
		
		ProductReview review  = new ProductReview();
		review.setComment(reviewDto.getComment());
		review.setRating(reviewDto.getRating());
		review.setProduct(product);
		productReviewRepository.save(review);
	}
	
}
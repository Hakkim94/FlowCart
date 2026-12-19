package com.project.FlowCart.controller;

import org.springframework.web.bind.annotation.RestController;

import com.project.FlowCart.entity.Product;
import com.project.FlowCart.service.ProductService;

import java.util.List;
import java.util.Locale.Category;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired 
    private ProductService productService;

    @GetMapping
	public Map<String, Object> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size) {
		
		return productService.getAllProducts(page, size);
	}

    @GetMapping("/{id}")
    public Product GetProductByID(@PathVariable Long id){
        return productService.getProductById(id);

    }

    @GetMapping("/search")
    public List<Product> SearchProduct(@RequestParam(required = false) String Category , @RequestParam(required = false) Double MinPrice, @RequestParam(required = false) Double MaxPrice, @RequestParam(required = false) String Keyword, @RequestParam(required = false) Double Ratings) {
        return productService.searchProducts(Category, MinPrice, MaxPrice, Keyword, Ratings);
    }
    
    
}

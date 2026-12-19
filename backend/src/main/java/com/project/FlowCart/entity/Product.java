package com.project.FlowCart.entity;
import java.util.List;
import java.util.stream.Collectors;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


@Entity
@Table(name = "products")
public class Product {


    public List<ProductReview> getReviews() {
        return Reviews;
    }

    public void setReviews(List<ProductReview> reviews) {
        Reviews = reviews;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @Column(nullable = false)
    @NotBlank(message = "Name Field is Required")
    private String productName;

    public Product(Long productId, @NotBlank(message = "Name Field is Required") String productName,
            @NotNull(message = "Price Field is Required") Double price, String description, Double ratings, String Category,
            @NotBlank(message = "Seller Field is Required") String seller,
            @NotNull(message = "Stock Field is Required") Integer stock, List<String> images) {
        this.productId = productId;
        this.productName = productName;
        this.price = price;
        this.Category = Category;
        this.description = description;
        this.ratings = ratings;
        this.seller = seller;
        this.stock = stock;
        this.images = images.stream().map( url -> new ProductImage(url,this)).collect(Collectors.toList());
        
  
       
    }

    @Column(nullable = false)
    @NotNull(message = "Price Field is Required")
    private Double price;

    private String Category;

   
    
    private String description;
    
    
    private Double ratings;
    
    @Column(nullable = false)
    @NotBlank(message = "Seller Field is Required")
    private String seller;

    @Column(nullable = false)
    @NotNull (message = "Stock Field is Required")
    private Integer stock;

    private Integer numsOfReviews;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name="Product_id") 
    private List<ProductImage> images;
    	
    
    
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name="Product_id") 
    private List<ProductReview> Reviews;

    

    // Required by JPA
    public Product() {
    }
    
    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }
    
    public Double getPrice() {
        return price;
    }
    
    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return Category;
    }

    public void setCategory(String category) {
        Category = category;
    }
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getRatings() {
        return ratings;
    }

    public void setRating(Double ratings) {
        this.ratings = ratings;
    }

    public String getSeller() {
        return seller;
    }

    public void setSeller(String seller) {
        this.seller = seller;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public Integer getNumsOfReviews() {
        return numsOfReviews;
    }

    public void setNumsOfReviews(Integer numsOfReviews) {
        this.numsOfReviews = numsOfReviews;

    }
    public List<ProductImage> getImages() {
        return images;
    }

    public void setImages(List<ProductImage> images) {
        this.images = images;
    }
}

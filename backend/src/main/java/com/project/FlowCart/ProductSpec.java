package com.project.FlowCart;

import org.springframework.data.jpa.domain.Specification;

import com.project.FlowCart.entity.Product;

public class ProductSpec {
    
    public static Specification<Product> hasCategory(String Category){

        return (root, query, cb) -> Category == null ?  null : cb.equal(root.get("Category"), Category);
    }

    public static Specification<Product> hasPriceFilter(Double MinPrice, Double MaxPrice){
        return(root, query, cb) -> { 
        if(MinPrice == null && MaxPrice== null) return null;

        if(MinPrice == null) return cb.lessThanOrEqualTo(root.get("price"), MaxPrice);

        if(MaxPrice == null) return cb.greaterThanOrEqualTo(root.get("price"), MinPrice);

        return cb.between(root.get("price"), MinPrice, MaxPrice);

        };

    }

    public static Specification<Product> hasNameAndDescriptionMatch(String keyword){
        
        return(root, query, cb) -> {
            if(keyword == null || keyword.isBlank()) return null;

            return cb.or(
                cb.like(root.get("productName"), "%"+ keyword.toLowerCase()+ "%"),
                cb.like(root.get("description"),"%"+ keyword.toLowerCase()+"%")

            );
        };
    }

    public static Specification<Product> hasRatings(Double ratings){
        return(root, query, cb) -> {
            return cb.greaterThanOrEqualTo(root.get("ratings"), ratings);
        };
    }


}

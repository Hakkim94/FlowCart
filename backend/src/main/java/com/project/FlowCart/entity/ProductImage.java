package com.project.FlowCart.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;


@Entity
public class ProductImage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    private String PublicId;

    private String url;

    public Long getId() {
        return Id;
    }

    public ProductImage(Long id, String publicId, String url) {
        Id = id;
        PublicId = publicId;
        this.url = url;
    }

    public void setId(Long id) {
        Id = id;
    }

    public String getPublicId() {
        return PublicId;
    }

    public void setPublicId(String publicId) {
        PublicId = publicId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @ManyToOne
    @JoinColumn(name="Product_id") 
    private Product product;

    public ProductImage(String url, Product product){
        this.url = "/uploads"+url;
        this.PublicId = url;
        this.product = product;

    }
    public ProductImage() {
    super();
}
    

}

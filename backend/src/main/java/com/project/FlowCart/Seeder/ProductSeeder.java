package com.project.FlowCart.Seeder;

import java.util.List;
import com.project.FlowCart.entity.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.project.FlowCart.repository.ProductRepository;

@Component 
public class ProductSeeder implements CommandLineRunner{

    @Autowired 
    private ProductRepository productRepository;

    @Override
    public void run(String... args) throws Exception {
        
        if(productRepository.count()==0){
            List<Product> DemoProducts= List.of( new Product(
                        null,
                        "Samsung Galaxy S24",
                        74999.0,
                        "Samsung smartphone with AMOLED display",
                        4.5,
                        "phone",
                        "Samsung",
                        25,
                        List.of("/Product_image/1.webp")
                    ),

                    new Product(
                        null,
                        "Apple iPhone 15",
                        69900.0,
                        "Apple smartphone with A16 Bionic chip",
                        4.7,
                        "Phone",
                        "Apple",
                        15,
                        List.of("/Product_image/2.avif")

                    ),

                    new Product(
                        null,
                        "Sony WH-1000XM5",
                        29999.0,
                        "Wireless headphones with noise cancellation",
                        4.6,
                        "Headphone",
                        "Sony",
                        20,
                        List.of("/Product_image/3.jpg")

                      
                    ),

                    new Product(
                        null,
                        "HP Pavilion Laptop",
                        58999.0,
                        "Laptop suitable for programming and daily work",
                        4.3,
                        "Laptop",
                        "HP",
                        10,
                        List.of("/Product_image/4.webp")
                     
                    ),

                    new Product(
                        null,
                        "Logitech G102 Mouse",
                        1495.0,
                        "Gaming mouse with adjustable DPI",
                        4.4,
                        "Mouse",
                        "Logitech",
                        50,
                        List.of("Product_image/5.jpeg")
                       
                    ),

                    new Product(
                        null,
                        "boAt Rockerz 450",
                        1499.0,
                        "Wireless Bluetooth headphones",
                        4.1,
                        "Headphone",
                        "boAt",
                        35,
                         List.of("/Product_image/6.jpeg")

                    ),

                    new Product(
                        null,
                        "Dell Inspiron Laptop",
                        62999.0,
                        "Laptop for students and professionals",
                        4.2,
                        "Laptop",
                        "Dell",
                        8,
                         List.of("/Product_image/7.webp ")

                     
                    ),

                    new Product(
                        null,
                        "JBL Flip 6",
                        9999.0,
                        "Portable Bluetooth speaker",
                        4.5,
                        "Speaker",
                        "JBL",
                        18,
                         List.of("/Product_image/8.png")
                    )
                );
                productRepository.saveAll(DemoProducts);

                System.out.println(" Demo Product Stored");


    }
    else{
        System.out.println(" Product Already Exist");
    }

    
  
}
    

}

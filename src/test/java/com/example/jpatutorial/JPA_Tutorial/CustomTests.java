package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.ProductEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.util.List;

@SpringBootTest
public class CustomTests {
    @Autowired
    private ProductRepository productRepository;

    @Test
    public void productTest() {
        List<ProductEntity> products = productRepository.findAll();
        System.out.println(products);
    }

    @Test
    public void pTest() {
        ProductEntity productEntity = ProductEntity.builder()
                .sku(989709809L).
                title("Chocolate")
                .price(BigDecimal.valueOf(145.54))
                .quantity(12)
                .build();
        ProductEntity savedProductEntity = productRepository.save(productEntity);
        System.out.println(savedProductEntity);
    }

    @Test
    public void getTest() {
        List<ProductEntity> entities = productRepository.findAll();
        entities.forEach(entity -> System.out.println(entity));
    }

    @Test
    public void findByTitle() {
        ProductEntity product = productRepository.findByTitle("Capo");
        System.out.println(product);
    }
}

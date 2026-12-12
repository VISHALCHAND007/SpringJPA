package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.ProductEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
        entities.forEach(System.out::println);
    }

    @Test
    public void findByTitle() {
        ProductEntity product = productRepository.findByTitle("Capo");
//        System.out.println(product);

        List<ProductEntity> products = productRepository.findByCreatedAtBetween(LocalDateTime.now().minusDays(1), LocalDateTime.now().plusDays(1));
//        for(ProductEntity prod: products) {
//            System.out.println(prod);
//        }

        List<ProductEntity> productsNew = productRepository.findByTitleContainingOrderByIdDesc("c");
//        for(ProductEntity prod: productsNew) {
//            System.out.println(prod);
//        }

        List<ProductEntity> productsFound = productRepository.findByTitleOrPrice("Capo", BigDecimal.valueOf(19.98));
        for(ProductEntity prod: productsFound) {
            System.out.println(prod);
        }
    }
}

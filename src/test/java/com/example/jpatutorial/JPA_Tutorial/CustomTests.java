package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.ProductEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.ProductRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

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
}

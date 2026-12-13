package com.example.jpatutorial.JPA_Tutorial.repositories;

import com.example.jpatutorial.JPA_Tutorial.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    //query to find something: find by name
    ProductEntity findByTitle(String s);


    //query to find the users in given time range
    List<ProductEntity> findByCreatedAtBetween(LocalDateTime startDate, LocalDateTime endDate);

    //query to find users in desc order
    List<ProductEntity> findByTitleContainingOrderByIdDesc(String query);

    //query to find users with two params using OR
    List<ProductEntity> findByTitleOrPrice(String title, BigDecimal price);

}

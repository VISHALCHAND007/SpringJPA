package com.example.jpatutorial.JPA_Tutorial.repositories;

import com.example.jpatutorial.JPA_Tutorial.entities.InsuranceEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InsuranceRepository extends JpaRepository<InsuranceEntity, Long> {
}
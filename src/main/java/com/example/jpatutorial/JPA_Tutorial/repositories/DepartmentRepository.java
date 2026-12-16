package com.example.jpatutorial.JPA_Tutorial.repositories;

import com.example.jpatutorial.JPA_Tutorial.entities.DepartmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long> {
}
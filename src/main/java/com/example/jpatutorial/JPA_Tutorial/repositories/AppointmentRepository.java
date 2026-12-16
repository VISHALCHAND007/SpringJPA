package com.example.jpatutorial.JPA_Tutorial.repositories;

import com.example.jpatutorial.JPA_Tutorial.entities.AppointmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {
}
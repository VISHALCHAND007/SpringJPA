package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.InsuranceEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.InsuranceRepository;
import com.example.jpatutorial.JPA_Tutorial.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;

    @Test
    public void insuranceTest() {
        InsuranceEntity insurance = InsuranceEntity.builder()
                .insuranceId(12398595L)
                .provider("HDFC")
                .validUpto(LocalDateTime.of(2029, 10, 1, 12, 0, 0))
                .build();

        PatientEntity patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);
    }
}

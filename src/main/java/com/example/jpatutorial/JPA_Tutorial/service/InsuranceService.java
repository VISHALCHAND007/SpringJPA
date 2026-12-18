package com.example.jpatutorial.JPA_Tutorial.service;

import com.example.jpatutorial.JPA_Tutorial.entities.InsuranceEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.InsuranceRepository;
import com.example.jpatutorial.JPA_Tutorial.repositories.PatientRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InsuranceService {
    private final InsuranceRepository insuranceRepository;
    private final PatientRepository patientRepository;

    @Transactional
    public PatientEntity assignInsuranceToPatient(InsuranceEntity insurance, Long patientId) {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow(() ->
                new EntityNotFoundException("Patient not found with Id: " + patientId));

        patient.setInsurance(insurance); // this will auto save the transaction as we are using transactional
        //to keep the di-directional flow maintained
        insurance.setPatient(patient);
        return patient;
    }

    @Transactional
    public PatientEntity dissociateInsuranceFromPatient(Long patientId) {
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow(() -> new EntityNotFoundException("Patient not found with Id: "+ patientId));

        patient.setInsurance(null);
        return patient;
    }
}

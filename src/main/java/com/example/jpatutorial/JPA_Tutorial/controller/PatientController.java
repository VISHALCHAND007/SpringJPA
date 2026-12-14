package com.example.jpatutorial.JPA_Tutorial.controller;

import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.PatientRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "/patients")
public class PatientController {
    private final PatientRepository patientRepository;

    PatientController(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    @GetMapping
    public ResponseEntity<List<PatientEntity>> findBy(
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "ASC") Sort.Direction sortDirection) {
        List<PatientEntity> patientEntities = patientRepository.findBy(Sort.by(sortDirection, sortBy, "id")); // to that if first param fails it sorts on the basis of second property and so on
        return ResponseEntity.ok(patientEntities);
    }

    @GetMapping(path = "/pageable")
    public ResponseEntity<PagedModel<PatientEntity>> findAll(@RequestParam(defaultValue = "0") String page) {
        Pageable pageable = PageRequest.of(Integer.parseInt(page), 10, Sort.by(Sort.Direction.ASC, "name"));
        return ResponseEntity.ok(new PagedModel<>(patientRepository.findAllPatients(pageable)));
    }
}

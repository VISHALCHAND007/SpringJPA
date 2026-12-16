package com.example.jpatutorial.JPA_Tutorial.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class DoctorEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 120)
    private String name;

    @Column(length = 200)
    private String specialization;

    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @OneToMany(mappedBy = "doctor")
    @ToString.Exclude
    private List<AppointmentEntity> appointments;

    @ManyToMany(mappedBy = "doctors")
    @ToString.Exclude
    private Set<DepartmentEntity> departments= new HashSet<>();
}


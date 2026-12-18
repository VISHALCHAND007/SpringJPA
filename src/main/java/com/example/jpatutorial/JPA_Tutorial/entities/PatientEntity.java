package com.example.jpatutorial.JPA_Tutorial.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "patient",
        indexes = @Index(name = "date_of_birth_index", columnList = "date_of_birth"),
        uniqueConstraints = @UniqueConstraint(name = "name_email_unique", columnNames = {"name", "email"}))
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PatientEntity {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private LocalDate dateOfBirth;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @ToString.Exclude
    @CreationTimestamp
    private LocalDateTime createdAt;

    @ToString.Exclude
    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToOne(cascade = {CascadeType.PERSIST, CascadeType.MERGE, CascadeType.REMOVE}, orphanRemoval = true)
    //persist: save and merge: update
    @JoinColumn(name = "patient_insurance_id") // owning side
    private InsuranceEntity insurance;

    @OneToMany(mappedBy = "patient", orphanRemoval = true, cascade = {CascadeType.REMOVE}, fetch = FetchType.EAGER)
    //when the patient is removed then all the appointments will be auto deleted as well
//    @ToString.Exclude //inverse side: means the patient can live without an appointment.
    private List<AppointmentEntity> appointments = new ArrayList<>();
}


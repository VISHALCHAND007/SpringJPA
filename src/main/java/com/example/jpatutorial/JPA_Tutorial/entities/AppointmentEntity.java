package com.example.jpatutorial.JPA_Tutorial.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Builder
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String reason;

    @Column(nullable = false, length = 500)
    private LocalDateTime appointmentTime;

    @ManyToOne //owning side: as the appointment can't live without a Patient. Appointment will be created only when the a patient books it.
    @JoinColumn(name = "patient_id", nullable = false)
    private PatientEntity patient;

    @ManyToOne //owning side
    @JoinColumn(name = "doctor_id", nullable = false)
    private DoctorEntity doctor;
}

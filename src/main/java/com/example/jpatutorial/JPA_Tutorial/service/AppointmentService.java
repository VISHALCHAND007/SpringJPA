package com.example.jpatutorial.JPA_Tutorial.service;

import com.example.jpatutorial.JPA_Tutorial.entities.AppointmentEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.DoctorEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.AppointmentRepository;
import com.example.jpatutorial.JPA_Tutorial.repositories.DoctorRepository;
import com.example.jpatutorial.JPA_Tutorial.repositories.PatientRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {
    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    @Transactional
    public AppointmentEntity createNewAppointment(
            AppointmentEntity appointment,
            Long patientId,
            Long doctorId
    ) {
        DoctorEntity doctor = doctorRepository.findById(doctorId).orElseThrow();
        PatientEntity patient = patientRepository.findById(patientId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        ///to keep the bidirectional consistency
        patient.getAppointments().add(appointment);

       return appointmentRepository.save(appointment);
    }

    @Transactional
    public AppointmentEntity reAssignAppointmentToNewDoctor(Long newDoctorId, Long appointmentId) {
        DoctorEntity doctor = doctorRepository.findById(newDoctorId).orElseThrow();
        AppointmentEntity appointment = appointmentRepository.findById(appointmentId).orElseThrow();

        appointment.setDoctor(doctor);

        //to maintain the bidirectional consistency
        doctor.getAppointments().add(appointment);

        return appointment;
    }
}

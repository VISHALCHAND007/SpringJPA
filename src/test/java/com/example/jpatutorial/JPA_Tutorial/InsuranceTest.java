package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.AppointmentEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.InsuranceEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.AppointmentRepository;
import com.example.jpatutorial.JPA_Tutorial.repositories.InsuranceRepository;
import com.example.jpatutorial.JPA_Tutorial.service.AppointmentService;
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
    @Autowired
    private AppointmentService appointmentService;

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

    @Test
    public void createAppointment() {
        AppointmentEntity appointment = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2027, 12, 17, 13, 0, 0))
                .reason("Headache")
                .build();
        AppointmentEntity createdAppointment= appointmentService.createNewAppointment(appointment, 2L, 1L);
        System.out.println(createdAppointment);

        //now let's try to re assign this same appointment to new doctor
        AppointmentEntity updatedAssignment = appointmentService.reAssignAppointmentToNewDoctor(2L, appointment.getId());
        System.out.println(updatedAssignment);
    }
}

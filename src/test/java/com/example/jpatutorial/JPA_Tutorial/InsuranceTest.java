package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.entities.AppointmentEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.InsuranceEntity;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.PatientRepository;
import com.example.jpatutorial.JPA_Tutorial.service.AppointmentService;
import com.example.jpatutorial.JPA_Tutorial.service.InsuranceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {
    @Autowired
    private InsuranceService insuranceService;
    @Autowired
    private AppointmentService appointmentService;
    @Autowired
    private PatientRepository patientRepository;

    @Test
    public void insuranceTest() {
        InsuranceEntity insurance = InsuranceEntity.builder()
                .insuranceId(12398595L)
                .provider("HDFC")
                .validUpto(LocalDateTime.of(2029, 10, 1, 12, 0, 0))
                .build();

        PatientEntity patient = insuranceService.assignInsuranceToPatient(insurance, 1L);
        System.out.println(patient);


        ///let's now try to disassociate the insurance
        PatientEntity updatedPatient = insuranceService.dissociateInsuranceFromPatient(patient.getId());
        System.out.println(updatedPatient);
    }

    @Test
    public void createAppointment() {
        AppointmentEntity appointment = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2027, 12, 17, 13, 0, 0))
                .reason("Headache")
                .build();
        AppointmentEntity createdAppointment= appointmentService.createNewAppointment(appointment, 2L, 1L);
        System.out.println(createdAppointment);

        //now let's try to re-assign this same appointment to new doctor
        AppointmentEntity updatedAssignment = appointmentService.reAssignAppointmentToNewDoctor(2L, appointment.getId());
        System.out.println(updatedAssignment);
    }

    @Test
    public void customCascadingTest() {
        /*
         * Create three appointment and assign them to a patient and then try to delete the patient itself. Check if it deleted those appointments as
         *  well or not?
         */

        AppointmentEntity appointment1 = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2026, 12, 20, 13, 0, 0))
                .reason("Leg Pain")
                .build();

        AppointmentEntity appointment2 = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2026, 12, 20, 14, 0, 0))
                .reason("Skin infection")
                .build();

        AppointmentEntity appointment3 = AppointmentEntity.builder()
                .appointmentTime(LocalDateTime.of(2026, 12, 20, 15, 0, 0))
                .reason("Sacroilitis")
                .build();

        appointmentService.createNewAppointment(appointment1, 1L, 2L);
        appointmentService.createNewAppointment(appointment2, 1L, 1L);
        appointmentService.createNewAppointment(appointment3, 1L, 2L);

        System.out.println("now removing !!!");
        patientRepository.deleteById(1L);
    }
}

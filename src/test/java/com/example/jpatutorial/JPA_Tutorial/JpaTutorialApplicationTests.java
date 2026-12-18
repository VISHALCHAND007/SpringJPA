package com.example.jpatutorial.JPA_Tutorial;

import com.example.jpatutorial.JPA_Tutorial.dto.BloodGroupCountResponse;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import com.example.jpatutorial.JPA_Tutorial.repositories.PatientRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
class JpaTutorialApplicationTests {
    @Autowired
    private PatientRepository patientRepository;

    @Test
    void patientRepositoryTests() {
//		Optional<PatientEntity> patientEntity = patientRepository.findByName("Vishal Chand");
//		System.out.println(patientEntity);

//        List<PatientEntity> patients = patientRepository.findByIdGreaterThan(1L);
//		List<PatientEntity> patients = patientRepository.findByNameIgnoreCaseContainingOrderByIdDesc("al");
//		List<PatientEntity> patients = patientRepository.findByBloodGroup(BloodGroupType.B_NEGATIVE);
//        List<PatientEntity> patients = patientRepository.findByDOBLessThan(
//				LocalDate.of(1997, 3, 21));
//		List<PatientEntity> patients = patientRepository.findAllPatients();
//        for (PatientEntity patientEntity : patients) {
//            System.out.println(patientEntity);
//        }

//		List<Object[]> bloodGroupCounts = patientRepository.countEachBloodGroupType();
//		for(Object[] bloodGroup: bloodGroupCounts) {
//			System.out.println(bloodGroup[0] +" "+bloodGroup[1]);
//		}

        ///update
//        int updatedRows = patientRepository.updateNameWithId("Neeraj Kashyap", 2L);
//        System.out.println(updatedRows);


//        List<BloodGroupCountResponse> response = patientRepository.countEachBloodGroupTypeCustom();
//        for (BloodGroupCountResponse bloodGroup : response) {
//            System.out.println(bloodGroup);
//        }
        Page<PatientEntity> patients = patientRepository.getAllPatientsPaginated(
                PageRequest.of(2, 2, Sort.by("name"))
        );
        for (PatientEntity patientEntity : patients) {
            System.out.println(patientEntity);
        }
    }

    @Test
    public void nPlusOneProblemTest() {
        List<PatientEntity> patients = patientRepository.findAllPatientsWithAppointments();
        System.out.println(patients);
    }
}

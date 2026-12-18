package com.example.jpatutorial.JPA_Tutorial.repositories;

import com.example.jpatutorial.JPA_Tutorial.dto.BloodGroupCountResponse;
import com.example.jpatutorial.JPA_Tutorial.entities.BloodGroupType;
import com.example.jpatutorial.JPA_Tutorial.entities.PatientEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.web.PagedModel;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {
    Optional<PatientEntity> findByName(String name);

    List<PatientEntity> findByIdGreaterThan(Long id);

    List<PatientEntity> findByNameIgnoreCaseContainingOrderByIdDesc(String pattern);
    ///writing custom queries with JPQL/SQL

    @Query("select p from PatientEntity p where p.bloodGroup = ?1")
    List<PatientEntity> findByBloodGroup(@Param("bloodGroup") BloodGroupType bloodGroup);

    @Query("select p from PatientEntity p where p.dateOfBirth > :dateOfBirth")
    List<PatientEntity> findByDOBLessThan(@Param("dateOfBirth") LocalDate dateOfBirth);

    @Query("select p.bloodGroup, Count(p) from PatientEntity p group by p.bloodGroup")
    List<Object[]> countEachBloodGroupType();

    ///using projection to get response of our custom class type
    @Query("select new com.example.jpatutorial.JPA_Tutorial.dto.BloodGroupCountResponse(p.bloodGroup, Count(p))" +
            "from PatientEntity p group by p.bloodGroup")
    List<BloodGroupCountResponse> countEachBloodGroupTypeCustom();

    ///using native queries
    @Query(value = "select * from patient", nativeQuery = true)
    List<PatientEntity> findAllPatients();

    ///updating something into the db
    @Modifying
    @Transactional
    @Query("Update PatientEntity p set p.name = :name where id = :id")
    int updateNameWithId(@Param("name") String name, @Param("id") Long id);

    ///pagination
    @Query(value = "select * from patient", nativeQuery = true)
    Page<PatientEntity> getAllPatientsPaginated(Pageable pageable);

    ///ordering data
//    @Query("select p from PatientEntity p order by name")
    @Query("select p from PatientEntity p")
    List<PatientEntity> findBy(Sort sort);

    @Query("select p from PatientEntity p")
    Page<PatientEntity> findAllPatients(Pageable pageable);

    @Query("select p from PatientEntity p left join fetch p.appointments")
    List<PatientEntity> findAllPatientsWithAppointments();
}

package com.hospital.healthsync.systemmodule.patientmodule;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;


@Repository
public interface PatientRepository extends JpaRepository<PatientEntity, Long> {


        Optional<PatientEntity> findByIdAndDeletedFalse(Long id);

        List<PatientEntity> findByDeletedFalse();


}


package com.hospital.healthsync.systemmodule.doctormodule.repository;

import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<DoctorEntity, Long> {
  Optional<DoctorEntity> findByIdAndDeletedFalse(Long id);

  List<DoctorEntity> findByDeletedFalse();

  Optional<DoctorEntity> findByUserEmail(String email);


}

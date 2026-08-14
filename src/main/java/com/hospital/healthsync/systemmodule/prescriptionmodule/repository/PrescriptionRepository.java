package com.hospital.healthsync.systemmodule.prescriptionmodule.repository;


import com.hospital.healthsync.systemmodule.prescriptionmodule.entity.PrescriptionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrescriptionRepository extends JpaRepository<PrescriptionEntity, Long> {

    List<PrescriptionEntity> findByDeletedFalse();

    Optional<PrescriptionEntity> findByIdAndDeletedFalse(Long id);
}

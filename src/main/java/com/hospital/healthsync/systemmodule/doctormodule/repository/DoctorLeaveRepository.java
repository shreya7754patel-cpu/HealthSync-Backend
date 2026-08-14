package com.hospital.healthsync.systemmodule.doctormodule.repository;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorLeaveEntity;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DoctorLeaveRepository extends JpaRepository<DoctorLeaveEntity,Long> {

    Optional<DoctorLeaveEntity> findByIdAndDeletedFalse(Long id);

    List<DoctorLeaveEntity> findByDeletedFalse();
}

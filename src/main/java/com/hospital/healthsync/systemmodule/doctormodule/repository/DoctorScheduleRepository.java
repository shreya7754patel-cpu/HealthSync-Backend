package com.hospital.healthsync.systemmodule.doctormodule.repository;
import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorScheduleRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorScheduleResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface DoctorScheduleRepository extends JpaRepository<DoctorScheduleEntity,Long> {





    Optional<DoctorScheduleEntity> findByIdAndDeletedFalse(Long id);

    List<DoctorScheduleEntity> findByDeletedFalse();

}

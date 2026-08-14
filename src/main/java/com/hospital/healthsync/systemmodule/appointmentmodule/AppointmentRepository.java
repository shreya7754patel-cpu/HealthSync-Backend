package com.hospital.healthsync.systemmodule.appointmentmodule;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<AppointmentEntity, Long> {

    Optional<AppointmentEntity> findByIdAndDeletedFalse(Long id);

    List<AppointmentEntity> findByDeletedFalse();



    List<AppointmentEntity> findByDoctorIdAndDeletedFalse(Long doctorId);


}

package com.hospital.healthsync.systemmodule.receptionistmodule.repository;

import com.hospital.healthsync.systemmodule.receptionistmodule.entity.ReceptionistEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReceptionistRepository extends JpaRepository<ReceptionistEntity, Long> {



    Optional<ReceptionistEntity> findByIdAndDeletedFalse(Long id);

    List<ReceptionistEntity> findByDeletedFalse();

}

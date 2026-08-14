package com.hospital.healthsync.systemmodule.medicinemodule;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface MedicineRepository extends JpaRepository<MedicineEntity,Long> {

    List<MedicineEntity> findByDeletedFalse();


    Optional<MedicineEntity> findByIdAndDeletedFalse(Long id);


}

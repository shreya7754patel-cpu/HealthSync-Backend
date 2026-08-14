package com.hospital.healthsync.systemmodule.medicinemodule.service;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.request.MedicineRequestDto;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.response.MedicineResponseDto;
import java.util.List;
import java.util.Map;

public interface MedicineService {


     MedicineResponseDto createMedicine(MedicineRequestDto requestDto) ;

    List<MedicineResponseDto> getAllMedicines();

    String deleteMedicine(Long id);

    MedicineResponseDto patchMedicine(Long id, Map<String,Object> updates);

    MedicineResponseDto getMedicineById(Long id);
}


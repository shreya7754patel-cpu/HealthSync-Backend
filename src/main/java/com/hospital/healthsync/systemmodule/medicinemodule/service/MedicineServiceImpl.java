package com.hospital.healthsync.systemmodule.medicinemodule.service;


import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.medicinemodule.MedicineEntity;
import com.hospital.healthsync.systemmodule.medicinemodule.MedicineRepository;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.request.MedicineRequestDto;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.response.MedicineResponseDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.entity.PrescriptionEntity;
import com.hospital.healthsync.systemmodule.prescriptionmodule.repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;


@Service
public class MedicineServiceImpl implements MedicineService {


    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private PrescriptionRepository prescriptionRepository;


    @Override
    public MedicineResponseDto createMedicine(MedicineRequestDto requestDto) {


        MedicineEntity medicine = new MedicineEntity();

        medicine.setMedicineName(requestDto.getMedicineName());
        medicine.setDosage(requestDto.getDosage());
        medicine.setDuration(requestDto.getDuration());
        medicine.setFrequency(requestDto.getFrequency());
        medicine.setInstructions(requestDto.getInstructions());
        medicine.setDeleted(false);


        // Prescription Mapping
        if(requestDto.getPrescriptionId() != null){

            PrescriptionEntity prescription =
                    prescriptionRepository.findByIdAndDeletedFalse(
                                    requestDto.getPrescriptionId())
                            .orElseThrow(() -> new ResourceNotFoundException("Prescription not found"));


            medicine.setPrescription(prescription);

        }

        MedicineEntity saved = medicineRepository.save(medicine);


        return mapToResponse(saved);



    }

    @Override
    public List<MedicineResponseDto> getAllMedicines() {

        return medicineRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }

    // GET BY ID
    @Override
    public MedicineResponseDto getMedicineById(Long id){


        MedicineEntity medicine =
                medicineRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Medicine not found"));


        return mapToResponse(medicine);

    }



    // UPDATE
    @Override
    public MedicineResponseDto patchMedicine(Long id, Map<String,Object> updates) {

        MedicineEntity medicine = medicineRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));


        if (updates.containsKey("medicineName")) {
            medicine.setMedicineName((String) updates.get("medicineName"));

        }

        if (updates.containsKey("dosage")) {
            medicine.setDosage((String) updates.get("dosage"));
        }
        if (updates.containsKey("duration")) {

            medicine.setDuration((String) updates.get("duration"));

        }


        if (updates.containsKey("frequency")) {
            medicine.setFrequency((String) updates.get("frequency"));

        }


        if (updates.containsKey("instructions")) {
            medicine.setInstructions((String) updates.get("instructions"));

        }


        MedicineEntity updated = medicineRepository.save(medicine);


        return mapToResponse(updated);
    }



    // SOFT DELETE
    @Override
    public String deleteMedicine(Long id) {


        MedicineEntity medicine =
                medicineRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() -> new ResourceNotFoundException("Medicine not found"));
        medicine.setDeleted(true);


        medicineRepository.save(medicine);

        return "Medicine Deleted Successfully";
    }







    private MedicineResponseDto mapToResponse(
            MedicineEntity medicine) {


        MedicineResponseDto response = new MedicineResponseDto();

        response.setId(medicine.getId());
        response.setMedicineName(medicine.getMedicineName());
        response.setDosage(medicine.getDosage());
        response.setDuration(medicine.getDuration());
        response.setFrequency(medicine.getFrequency());
        response.setInstructions(medicine.getInstructions());



        if(medicine.getPrescription() != null){

            response.setPrescriptionId(
                    medicine.getPrescription().getId()
            );

        }


        return response;

    }
}

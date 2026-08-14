package com.hospital.healthsync.systemmodule.prescriptionmodule.service;

import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.request.PrescriptionRequestDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.response.PrescriptionResponseDto;
import jakarta.validation.Valid;

import java.util.List;
import java.util.Map;

public interface PrescriptionService {



    PrescriptionResponseDto patchPrescription(Long id, Map<String, Object> updates);

    String deletePrescription(Long id);

    //PrescriptionResponseDto updatePrescription(Long id, PrescriptionRequestDto requestDto);

    PrescriptionResponseDto getPrescriptionById(Long id);

    List<PrescriptionResponseDto> getAllPrescriptions();

    PrescriptionResponseDto createPrescription(PrescriptionRequestDto requestDto);

}

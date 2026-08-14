package com.hospital.healthsync.systemmodule.patientmodule.service;

import com.hospital.healthsync.systemmodule.patientmodule.dto.request.PatientRequestDto;
import com.hospital.healthsync.systemmodule.patientmodule.dto.response.PatientResponseDto;
import java.util.List;



public interface PatientService {




    PatientResponseDto getPatientById(Long id);

    PatientResponseDto createPatient(PatientRequestDto patientRequest);


    List<PatientResponseDto> getAllPatient();


    PatientResponseDto patchUpdatePatient(Long id, PatientRequestDto patientRequest);

    //void deletePatient(Long id);

    PatientResponseDto deletePatient(Long id);




}


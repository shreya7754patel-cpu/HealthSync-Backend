package com.hospital.healthsync.systemmodule.doctormodule.service;


import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorResponseDto;
import java.util.List;


public interface DoctorService {
    DoctorResponseDto saveDoctor(DoctorRequestDto doctorRequest);

    List<DoctorResponseDto> getAllDoctors();

    DoctorResponseDto getDoctorById(Long id);

    DoctorResponseDto updateDoctor(Long id, DoctorRequestDto doctorRequest);

    void deleteDoctor(Long id);

}


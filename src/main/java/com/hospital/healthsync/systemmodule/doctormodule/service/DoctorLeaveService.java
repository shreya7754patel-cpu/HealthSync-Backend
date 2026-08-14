package com.hospital.healthsync.systemmodule.doctormodule.service;


import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorLeaveRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorLeaveResponseDto;

import java.util.List;

public interface DoctorLeaveService {



    DoctorLeaveResponseDto saveDoctorLeave( DoctorLeaveRequestDto request);

    List<DoctorLeaveResponseDto> getAllDoctorLeave();

    DoctorLeaveResponseDto findLeaveById(Long id);

    DoctorLeaveResponseDto updateLeave(Long id, DoctorLeaveRequestDto leave);

    void deleteLeave(Long id);



}

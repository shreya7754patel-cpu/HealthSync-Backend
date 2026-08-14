package com.hospital.healthsync.systemmodule.doctormodule.service;

import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorScheduleRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorScheduleResponseDto;
import jakarta.validation.Valid;

import java.util.List;


public interface DoctorScheduleService {



    DoctorScheduleResponseDto saveDoctorSchedule(@Valid DoctorScheduleRequestDto request);

    List<DoctorScheduleResponseDto> getAllDoctorSchedule();

    DoctorScheduleResponseDto getDoctorScheduleById(Long id);

    DoctorScheduleResponseDto updateDoctorSchedule(Long id, DoctorScheduleRequestDto request);

    String deleteDoctorSchedule(Long id);
}

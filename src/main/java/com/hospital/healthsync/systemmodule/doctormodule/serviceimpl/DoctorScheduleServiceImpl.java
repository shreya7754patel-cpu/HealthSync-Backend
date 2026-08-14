package com.hospital.healthsync.systemmodule.doctormodule.serviceimpl;


import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorScheduleRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorScheduleResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorScheduleEntity;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorRepository;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorScheduleRepository;
import com.hospital.healthsync.systemmodule.doctormodule.service.DoctorScheduleService;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
public class  DoctorScheduleServiceImpl implements DoctorScheduleService {


    @Autowired
    private DoctorScheduleRepository doctorScheduleRepository;

    @Autowired
    private DoctorRepository doctorRepository;



    // Save Schedule
    @Override
    public DoctorScheduleResponseDto saveDoctorSchedule(DoctorScheduleRequestDto request) {

        DoctorEntity doctor = doctorRepository.findByIdAndDeletedFalse(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        DoctorScheduleEntity schedule = new DoctorScheduleEntity();

        schedule.setDay(request.getDay());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setDoctor(doctor);

        DoctorScheduleEntity savedSchedule = doctorScheduleRepository.save(schedule);

        return mapToResponse(savedSchedule);
    }


    //
    @Override
    public List<DoctorScheduleResponseDto> getAllDoctorSchedule() {


        List<DoctorScheduleEntity> schedules =
                doctorScheduleRepository.findByDeletedFalse();

        return schedules.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public DoctorScheduleResponseDto getDoctorScheduleById(Long id) {
        DoctorScheduleEntity schedule =
                doctorScheduleRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Doctor Schedule not found"));

        return mapToResponse(schedule);
    }




    @Override
    public DoctorScheduleResponseDto updateDoctorSchedule(Long id, DoctorScheduleRequestDto request) {

        DoctorScheduleEntity schedule =
                doctorScheduleRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Doctor Schedule not found"));

        DoctorEntity doctor =
                doctorRepository.findByIdAndDeletedFalse(request.getDoctorId())
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Doctor not found"));

        schedule.setDay(request.getDay());
        schedule.setStartTime(request.getStartTime());
        schedule.setEndTime(request.getEndTime());
        schedule.setDoctor(doctor);

        DoctorScheduleEntity updated =
                doctorScheduleRepository.save(schedule);

        return mapToResponse(updated);


    }

    @Override
    public String deleteDoctorSchedule(Long id) {


        DoctorScheduleEntity schedule =
                doctorScheduleRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Doctor Schedule not found"));

        schedule.setDeleted(true);

        doctorScheduleRepository.save(schedule);

        return "Doctor Schedule Deleted Successfully";
    }


    // DTO Response
    private DoctorScheduleResponseDto mapToResponse(DoctorScheduleEntity schedule) {

        DoctorScheduleResponseDto response = new DoctorScheduleResponseDto();

        response.setId(schedule.getId());
        response.setDay(schedule.getDay());
        response.setStartTime(schedule.getStartTime());
        response.setEndTime(schedule.getEndTime());

        if (schedule.getDoctor() != null) {
            response.setDoctorId(schedule.getDoctor().getId());
        }

        return response;
    }


}


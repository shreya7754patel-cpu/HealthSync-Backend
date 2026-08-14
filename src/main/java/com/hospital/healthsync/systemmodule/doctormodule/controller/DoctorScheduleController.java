package com.hospital.healthsync.systemmodule.doctormodule.controller;
import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorScheduleRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorScheduleResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorScheduleEntity;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorScheduleRepository;
import com.hospital.healthsync.systemmodule.doctormodule.service.DoctorScheduleService;
import com.hospital.healthsync.systemmodule.doctormodule.serviceimpl.DoctorScheduleServiceImpl;
import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class DoctorScheduleController {


    @Autowired
    private DoctorScheduleServiceImpl doctorScheduleService;


    // Create Schedule---->
    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")    public ResponseEntity<DoctorScheduleResponseDto> saveDoctorSchedule(
            @Valid @RequestBody DoctorScheduleRequestDto request) {

        DoctorScheduleResponseDto response =
                doctorScheduleService.saveDoctorSchedule(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    //get all schedule---->
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<List<DoctorScheduleResponseDto>> getAllDoctorSchedule() {

        List<DoctorScheduleResponseDto> response =
                doctorScheduleService.getAllDoctorSchedule();

        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    //get schedule by id----->
 @GetMapping("/{id}")
 @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT')")
    public ResponseEntity<DoctorScheduleResponseDto> getDoctorScheduleById(
            @PathVariable Long id) {

        DoctorScheduleResponseDto response =
                doctorScheduleService.getDoctorScheduleById(id);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    // update schedule---->
    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<DoctorScheduleResponseDto> updateDoctorSchedule(
            @PathVariable Long id,
            @RequestBody DoctorScheduleRequestDto request) {

        DoctorScheduleResponseDto response =
                doctorScheduleService.updateDoctorSchedule(id, request);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    //soft deleted--->
    // Soft Delete
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteDoctorSchedule(
            @PathVariable Long id) {

        doctorScheduleService.deleteDoctorSchedule(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Doctor schedule deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
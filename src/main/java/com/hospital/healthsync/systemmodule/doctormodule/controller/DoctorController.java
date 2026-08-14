package com.hospital.healthsync.systemmodule.doctormodule.controller;

import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import com.hospital.healthsync.systemmodule.exception.ApiResponse;

import java.util.List;


@RestController
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<DoctorResponseDto> saveDoctor(@Valid @RequestBody DoctorRequestDto doctorRequest) {


        DoctorResponseDto doctorResponse = doctorService.saveDoctor(doctorRequest);

        return new ResponseEntity<>(doctorResponse, HttpStatus.CREATED);


    }

    // Get All Doctors
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT', 'RECEPTIONIST')")
    public ResponseEntity<List<DoctorResponseDto>> getAllDoctors() {

        List<DoctorResponseDto> doctorResponses = doctorService.getAllDoctors();

        return new ResponseEntity<>(doctorResponses, HttpStatus.OK);
    }

    // Get Doctor By id
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR', 'PATIENT', 'RECEPTIONIST')")
    public ResponseEntity<DoctorResponseDto> getDoctorById(@PathVariable Long id) {

        DoctorResponseDto doctorResponse = doctorService.getDoctorById(id);

        return new ResponseEntity<>(doctorResponse, HttpStatus.OK);
    }


    @PatchMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<DoctorResponseDto> updateDoctor(
            @PathVariable Long id,
            @RequestBody DoctorRequestDto doctorRequest) {

        DoctorResponseDto doctorResponse = doctorService.updateDoctor(id, doctorRequest);

        return new ResponseEntity<>(doctorResponse, HttpStatus.OK);
    }


    // Soft Delete Doctor
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deleteDoctor(@PathVariable Long id) {

        doctorService.deleteDoctor(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Doctor deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

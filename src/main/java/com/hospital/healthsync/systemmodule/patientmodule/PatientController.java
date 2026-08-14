package com.hospital.healthsync.systemmodule.patientmodule;

import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import com.hospital.healthsync.systemmodule.patientmodule.dto.request.PatientRequestDto;
import com.hospital.healthsync.systemmodule.patientmodule.dto.response.PatientResponseDto;
import com.hospital.healthsync.systemmodule.patientmodule.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {



    @Autowired
    private PatientService patientService;


    // Create Patient
    @PostMapping("/patient")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST')")
    public ResponseEntity<PatientResponseDto> createPatient(
             @RequestBody PatientRequestDto patientRequest) {



        PatientResponseDto patientResponse =
                patientService.createPatient(patientRequest);

        return new ResponseEntity<>(patientResponse, HttpStatus.CREATED);
    }


    // Get All Patients
    @GetMapping("/patient")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST', 'PATIENT')")    public ResponseEntity<List<PatientResponseDto>> getAllPatient() {

        List<PatientResponseDto> patientList =
                patientService.getAllPatient();

        return ResponseEntity.ok(patientList);
    }


    // Get Patient By id
    @GetMapping("/patient/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECEPTIONIST', 'PATIENT')")
    public ResponseEntity<PatientResponseDto> getPatientById(
            @PathVariable Long id) {

        PatientResponseDto patientResponse =
                patientService.getPatientById(id);

        return ResponseEntity.ok(patientResponse);
    }


    // Patch Update Patient
    @PatchMapping("/patient/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PATIENT')")
    public ResponseEntity<PatientResponseDto> patchUpdatePatient(
            @PathVariable Long id,
            @RequestBody PatientRequestDto patientRequest) {

        PatientResponseDto patientResponse =
                patientService.patchUpdatePatient(id, patientRequest);

        return ResponseEntity.ok(patientResponse);
    }


    //delete patient

    @DeleteMapping("/patient/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Patient deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }




    }

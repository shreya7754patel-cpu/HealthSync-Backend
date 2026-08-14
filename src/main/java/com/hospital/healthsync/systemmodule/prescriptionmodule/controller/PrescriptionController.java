package com.hospital.healthsync.systemmodule.prescriptionmodule.controller;


import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.request.PrescriptionRequestDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.dto.response.PrescriptionResponseDto;
import com.hospital.healthsync.systemmodule.prescriptionmodule.service.PrescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {


    @Autowired
    private PrescriptionService prescriptionService;





    // CREATE PRESCRIPTION

    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping
    public ResponseEntity<PrescriptionResponseDto> createPrescription(
            @RequestBody PrescriptionRequestDto requestDto) {


        PrescriptionResponseDto response = prescriptionService.createPrescription(requestDto);


        return new ResponseEntity<>(response, HttpStatus.CREATED);

    }


    // GET ALL PRESCRIPTIONS

    @PreAuthorize("hasAnyRole('DOCTOR','PATIENT','ADMIN')")
    @GetMapping
    public ResponseEntity<List<PrescriptionResponseDto>> getAllPrescriptions(){


        List<PrescriptionResponseDto> response =
                prescriptionService.getAllPrescriptions();


        return ResponseEntity.ok(response);

    }





    // GET PRESCRIPTION BY ID

    @PreAuthorize("hasAnyRole('DOCTOR','PATIENT','ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<PrescriptionResponseDto> getPrescriptionById(
            @PathVariable Long id){


        PrescriptionResponseDto response =
                prescriptionService.getPrescriptionById(id);


        return ResponseEntity.ok(response);

    }





    // UPDATE PRESCRIPTION

//    @PutMapping("/{id}")
//    public ResponseEntity<PrescriptionResponseDto> updatePrescription(
//            @PathVariable Long id,
//            @RequestBody PrescriptionRequestDto requestDto){
//
//
//        PrescriptionResponseDto response =
//                prescriptionService.updatePrescription(
//                        id,
//                        requestDto
//                );
//
//
//        return ResponseEntity.ok(response);
//
//    }





    // PATCH UPDATE

    @PreAuthorize("hasRole('DOCTOR')")
    @PatchMapping("/{id}")
    public ResponseEntity<PrescriptionResponseDto> patchPrescription(@PathVariable Long id, @RequestBody
    Map<String,Object> updates){


        PrescriptionResponseDto response =
                prescriptionService.patchPrescription(id, updates);


        return ResponseEntity.ok(response);

    }





    // SOFT DELETE

    // SOFT DELETE
    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deletePrescription(
            @PathVariable Long id) {

        prescriptionService.deletePrescription(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Prescription deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}


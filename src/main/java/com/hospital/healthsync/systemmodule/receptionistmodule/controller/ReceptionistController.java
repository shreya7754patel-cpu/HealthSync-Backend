package com.hospital.healthsync.systemmodule.receptionistmodule.controller;

import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import com.hospital.healthsync.systemmodule.receptionistmodule.dto.request.ReceptionistRequestDto;
import com.hospital.healthsync.systemmodule.receptionistmodule.dto.response.ReceptionistResponseDto;
import com.hospital.healthsync.systemmodule.receptionistmodule.service.ReceptionistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/receptionists")
public class ReceptionistController {


    @Autowired
    private ReceptionistService receptionistService;



    // Create Receptionist
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<ReceptionistResponseDto> createReceptionist(
            @Valid @RequestBody ReceptionistRequestDto receptionistRequest) {


        ReceptionistResponseDto response =
                receptionistService.createReceptionist(receptionistRequest);


        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    // Get All Receptionists
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping
    public ResponseEntity<List<ReceptionistResponseDto>>getAllReceptionists() {

        List<ReceptionistResponseDto> receptionistList =
                receptionistService.getAllReceptionists();

        return new ResponseEntity<>(
                receptionistList,
                HttpStatus.OK
        );
    }




    // Get Receptionist By id
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/{id}")
    public ResponseEntity<ReceptionistResponseDto> getReceptionistById(
            @PathVariable Long id) {


        ReceptionistResponseDto response =
                receptionistService.getReceptionistById(id);


        return new ResponseEntity<>(response, HttpStatus.OK);

    }

    // Update Receptionist
    @PreAuthorize("hasRole('ADMIN')")
    @PatchMapping("/{id}")
    public ResponseEntity<ReceptionistResponseDto> updateReceptionist(
            @PathVariable Long id,
            @RequestBody ReceptionistRequestDto receptionistRequest) {


        ReceptionistResponseDto response =
                receptionistService.updateReceptionist(id, receptionistRequest);


        return new ResponseEntity<>(response, HttpStatus.OK);
    }



    // Soft Delete Receptionist
    // Soft Delete Receptionist
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteReceptionist(
            @PathVariable Long id) {

        receptionistService.deleteReceptionist(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Receptionist deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}

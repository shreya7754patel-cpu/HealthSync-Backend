package com.hospital.healthsync.systemmodule.medicinemodule;


import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.request.MedicineRequestDto;
import com.hospital.healthsync.systemmodule.medicinemodule.dto.response.MedicineResponseDto;
import com.hospital.healthsync.systemmodule.medicinemodule.service.MedicineService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/medicine")
public class MedicineController {


    @Autowired
    private MedicineService medicineService;


    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
    @PostMapping
    public ResponseEntity<MedicineResponseDto> createMedicine(
            @RequestBody MedicineRequestDto requestDto) {

        MedicineResponseDto response =
                medicineService.createMedicine(requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }




        @PreAuthorize("hasAnyRole('DOCTOR','PATIENT','ADMIN')")
        @GetMapping
        public ResponseEntity<List<MedicineResponseDto>> getAllMedicines(){

            return ResponseEntity.ok(
                    medicineService.getAllMedicines()
            );

        }




        @PreAuthorize("hasAnyRole('DOCTOR','PATIENT','ADMIN')")
        @GetMapping("/{id}")
        public ResponseEntity<MedicineResponseDto> getById(
                @PathVariable Long id){

            return ResponseEntity.ok(
                    medicineService.getMedicineById(id)
            );

        }





    @PreAuthorize("hasAnyRole('DOCTOR','ADMIN')")
    @PatchMapping("/{id}")
        public ResponseEntity<MedicineResponseDto> patchMedicine(
                @PathVariable Long id,
                @RequestBody Map<String,Object> updates){


            return ResponseEntity.ok(
                    medicineService.patchMedicine(id,updates)
            );

        }



    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteMedicine(
            @PathVariable Long id) {

        medicineService.deleteMedicine(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Medicine deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    }


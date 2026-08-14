package com.hospital.healthsync.systemmodule.doctormodule.controller;
import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorLeaveRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorLeaveResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorLeaveEntity;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorRepository;
import com.hospital.healthsync.systemmodule.doctormodule.serviceimpl.DoctorLeaveServiceImpl;
import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctorleave")
public class DoctorLeaveController {

    @Autowired
    private DoctorLeaveServiceImpl doctorLeaveService;


    @PreAuthorize("hasRole('DOCTOR')")
    @PostMapping
    public ResponseEntity<DoctorLeaveResponseDto> saveDoctorLeave(
            @Valid @RequestBody DoctorLeaveRequestDto request) {

        DoctorLeaveResponseDto response = doctorLeaveService.saveDoctorLeave(request);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    //Get All Leave
    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<List<DoctorLeaveResponseDto>> getAllDoctorLeave() {

        List<DoctorLeaveResponseDto> leaveResponse = doctorLeaveService.getAllDoctorLeave();

        return new ResponseEntity<>(leaveResponse, HttpStatus.OK);
    }



    //Get Leave by id
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'DOCTOR')")
    public ResponseEntity<DoctorLeaveResponseDto> getLeaveById(@PathVariable Long id){

        DoctorLeaveResponseDto leaveResponse=doctorLeaveService.findLeaveById(id);


        return  new ResponseEntity<>(leaveResponse, HttpStatus.OK);
    }


   //Update Leave
    @PatchMapping("/{id}")
    @PreAuthorize("hasRole('DOCTOR')")
    public ResponseEntity updateLeaveById(@PathVariable Long id, @RequestBody DoctorLeaveRequestDto leave){

        DoctorLeaveResponseDto leaveResponse =doctorLeaveService.updateLeave(id, leave);

        return new ResponseEntity<>(leaveResponse,HttpStatus.OK);
    }


//    //Delete Leave
@DeleteMapping("/{id}")
@PreAuthorize("hasRole('DOCTOR')")
public ResponseEntity<ApiResponse<String>> deleteLeave(@PathVariable Long id) {

    doctorLeaveService.deleteLeave(id);

    ApiResponse<String> response = new ApiResponse<>(
            true,
            "Doctor leave deleted successfully",
            null
    );

    return new ResponseEntity<>(response, HttpStatus.OK);
}


}

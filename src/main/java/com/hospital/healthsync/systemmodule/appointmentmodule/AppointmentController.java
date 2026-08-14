package com.hospital.healthsync.systemmodule.appointmentmodule;
import com.hospital.healthsync.systemmodule.appointmentmodule.dto.request.AppointmentRequestDto;
import com.hospital.healthsync.systemmodule.appointmentmodule.dto.response.AppointmentResponseDto;
import com.hospital.healthsync.systemmodule.appointmentmodule.service.AppointmentService;
import com.hospital.healthsync.systemmodule.exception.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/appointments")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;


    //Book appointment-->
    @PreAuthorize("hasRole('PATIENT')")
    @PostMapping
    public ResponseEntity<AppointmentResponseDto> createAppointment(
            @RequestBody AppointmentRequestDto requestDto) {

         AppointmentResponseDto response =
                appointmentService.createAppointment(requestDto);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }



    //get all appointment ---->
    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @GetMapping
    public ResponseEntity<List<AppointmentResponseDto>> getAllAppointments() {

        return new ResponseEntity<>(
                appointmentService.getAllAppointments(),
                HttpStatus.OK);
    }



    @GetMapping("/doctor")
    @PreAuthorize("hasRole('DOCTOR')")
    public ResponseEntity<List<AppointmentResponseDto>> getDoctorAppointments(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                appointmentService.getDoctorAppointments(email));
    }



    //get appointment by id
    @PreAuthorize("hasAnyRole('ADMIN','DOCTOR','PATIENT','RECEPTIONIST')")
    @GetMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> getAppointmentById(
            @PathVariable Long id) {

        return new ResponseEntity<>(
                appointmentService.getAppointmentById(id),
                HttpStatus.OK);
    }


    // update appointment---->
    @PreAuthorize("hasAnyRole('ADMIN','RECEPTIONIST')")
    @PatchMapping("/{id}")
    public ResponseEntity<AppointmentResponseDto> updateAppointment(
            @PathVariable Long id,
            @RequestBody AppointmentRequestDto requestDto) {

        return new ResponseEntity<>(
                appointmentService.updateAppointment(id, requestDto),
                HttpStatus.OK);
    }


    //soft deleted Appointment--->
    // Soft Delete Appointment
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteAppointment(@PathVariable Long id) {

        appointmentService.deleteAppointment(id);

        ApiResponse<String> response = new ApiResponse<>(
                true,
                "Appointment deleted successfully",
                null
        );

        return new ResponseEntity<>(response, HttpStatus.OK);
    }

}



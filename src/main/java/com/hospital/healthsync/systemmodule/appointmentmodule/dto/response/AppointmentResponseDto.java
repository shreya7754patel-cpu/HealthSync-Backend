package com.hospital.healthsync.systemmodule.appointmentmodule.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;


@Data
public class AppointmentResponseDto {

    private Long id;

    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String status;

    private Long patientId;

    private Long doctorId;


}

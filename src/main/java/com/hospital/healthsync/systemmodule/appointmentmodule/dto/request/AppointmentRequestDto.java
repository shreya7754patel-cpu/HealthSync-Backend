package com.hospital.healthsync.systemmodule.appointmentmodule.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;


@Data
public class AppointmentRequestDto {


    private LocalDate appointmentDate;

    private LocalTime appointmentTime;

    private String status;

    private Long patientId;

    private Long doctorId;

}

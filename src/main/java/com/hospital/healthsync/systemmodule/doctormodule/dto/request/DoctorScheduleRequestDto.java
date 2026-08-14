package com.hospital.healthsync.systemmodule.doctormodule.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalTime;

@Data
public class DoctorScheduleRequestDto {

    @NotBlank(message = "Day is required")
    private String day;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    private  Long doctorId;


}

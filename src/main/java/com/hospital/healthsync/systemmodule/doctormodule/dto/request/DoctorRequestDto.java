package com.hospital.healthsync.systemmodule.doctormodule.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DoctorRequestDto {

    @NotBlank(message = "Doctor name is required")
    private String name;


    @NotBlank(message = "specialization is required")
    private String specialization;


    private Long userId;


    @NotNull(message = "calculation fee is required")
    private Double fees;

    private Long patientId;

    private  Long departmentId;
}

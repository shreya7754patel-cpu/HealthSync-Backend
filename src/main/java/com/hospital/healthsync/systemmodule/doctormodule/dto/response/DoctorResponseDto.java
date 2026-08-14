package com.hospital.healthsync.systemmodule.doctormodule.dto.response;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class DoctorResponseDto {

    private  Long id;

    @NotBlank(message = "Doctor name is required")
    private String name;


    @NotBlank(message = "specialization is required")
    private String specialization;


    @NotNull(message = "calculation fee is required")
    private Double fees;

    private Long patientId;

  //  private  Long appointmentId;

    private Long departmentId;
    private String departmentName;



}

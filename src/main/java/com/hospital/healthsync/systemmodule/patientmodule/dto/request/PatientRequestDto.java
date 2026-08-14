package com.hospital.healthsync.systemmodule.patientmodule.dto.request;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;


@Data
public class PatientRequestDto {




    @NotBlank(message = "Patient name is required")
    private String name;


    @NotNull(message="Date of birth is required")
    private LocalDate dob;


    @NotBlank(message = "Gender is required")
    private String gender;


    @NotBlank(message = "Address is required")
    private String address;


    @NotBlank(message = "Blood group is required")
    private String bloodGroup;


    private Long userId;


}

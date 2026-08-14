package com.hospital.healthsync.systemmodule.prescriptionmodule.dto.response;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PrescriptionResponseDto {


    private Long id;

    private String diagnosis;

    private String symptoms;

    private String advice;

    private String instructions;

    private LocalDate prescriptionDate;

    private  Long appointmentId;

    private List<Long> medicineIds;

}

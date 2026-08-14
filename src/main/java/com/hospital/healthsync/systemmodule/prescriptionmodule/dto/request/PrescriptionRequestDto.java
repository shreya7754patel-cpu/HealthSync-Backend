package com.hospital.healthsync.systemmodule.prescriptionmodule.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class PrescriptionRequestDto {

    private String diagnosis;

    private String symptoms;

    private String advice;

    private String instructions;

    private LocalDate prescriptionDate;

    private  Long appointmentId;

    private List<Long> medicineIds;

}

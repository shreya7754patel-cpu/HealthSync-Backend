package com.hospital.healthsync.systemmodule.medicinemodule.dto.response;


import lombok.Data;

@Data
public class MedicineResponseDto {

    private Long id;


    private String medicineName;


    private String dosage;


    private String duration;


    private String frequency;


    private String instructions;


    private Long prescriptionId;

}

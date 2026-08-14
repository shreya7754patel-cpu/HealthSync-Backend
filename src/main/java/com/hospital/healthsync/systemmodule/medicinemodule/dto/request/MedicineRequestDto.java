package com.hospital.healthsync.systemmodule.medicinemodule.dto.request;


import lombok.Data;


@Data
public class MedicineRequestDto {

    private String medicineName;


    private String dosage;


    private String duration;


    private String frequency;


    private String instructions;

     private Long  prescriptionId;
}

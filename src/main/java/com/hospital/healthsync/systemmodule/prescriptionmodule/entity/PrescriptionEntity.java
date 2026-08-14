package com.hospital.healthsync.systemmodule.prescriptionmodule.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.medicinemodule.MedicineEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@Table(name = "prescription")
public class PrescriptionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "diagnosis is required")
    private String diagnosis;

    private String symptoms;

    private String advice;

    private String instructions;       //For medicine

    private LocalDate prescriptionDate;

    private Boolean deleted = false;


    @OneToOne
    @JoinColumn(name = "appointment_id", unique = true)
    @JsonBackReference
    private AppointmentEntity appointment;


    @OneToMany(mappedBy = "prescription",cascade = CascadeType.ALL)
    private List<MedicineEntity> medicines;

}


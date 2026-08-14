package com.hospital.healthsync.systemmodule.medicinemodule;


import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.prescriptionmodule.entity.PrescriptionEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Data
@Table(name = "medicine")
public class MedicineEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String medicineName;


    @NotBlank
    private String dosage;


    @NotBlank
    private String duration;

    private String frequency;     // 1-0-1, 1-1-1


    @Column(nullable = false)
    private Boolean deleted = false;

    private String instructions;   // After Food / Before Food



    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private PrescriptionEntity prescription;

//    @ManyToOne
//    @JoinColumn(name = "appointment_id")
//    private AppointmentEntity appointment;




}

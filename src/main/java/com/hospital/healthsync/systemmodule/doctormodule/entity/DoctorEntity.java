package com.hospital.healthsync.systemmodule.doctormodule.entity;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospital.healthsync.systemmodule.Departmentmodule.DepartmentEntity;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "doctor")
public class DoctorEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Doctor name is required")
    private String name;


    @NotBlank(message = "specialization is required")
    private String specialization;




    @NotNull(message = "calculation fee is required")
    private Double fees;

    @Column(nullable = false)
    private Boolean deleted = false;



    @ManyToOne
    @JoinColumn(name = "department_id")
    @JsonBackReference
    private DepartmentEntity department;




    @OneToOne
    @JoinColumn(name="user_id")
    private UserEntity user;



    @OneToMany(mappedBy = "doctor")
    @JsonIgnore
    private List<AppointmentEntity> appointments;

    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;


//    @ManyToOne
//    @JoinColumn(name = "doctor_id")
//    private DoctorEntity doctor;


}

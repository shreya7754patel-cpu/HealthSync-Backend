package com.hospital.healthsync.systemmodule.patientmodule;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Entity
@Getter
@Setter
@Table(name="patients")
public class PatientEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "UHID is required")
    @Column(unique = true)
    private String uhid;

    @NotBlank(message = "Patient name is required")
    private String name;
    @NotNull(message = "Date of birth is required")
    private LocalDate dob;

    @NotBlank(message = "Gender is required")
    private String gender;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Blood group is required")
    private String bloodGroup;

    private boolean deleted = false;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @OneToMany(mappedBy = "patient")
    private List<AppointmentEntity> appointments;


}






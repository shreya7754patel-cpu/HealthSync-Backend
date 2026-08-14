package com.hospital.healthsync.systemmodule.doctormodule.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.time.LocalTime;


@Entity
@Data
@Table(name = "DoctorSchedule")
public class DoctorScheduleEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @NotBlank(message = "Day is required")
    private String day;

    @NotNull(message = "Start time is required")
    private LocalTime startTime;

    @NotNull(message = "End time is required")
    private LocalTime endTime;

    @Column(nullable = false)
    private Boolean deleted = false;


     @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctor;

}
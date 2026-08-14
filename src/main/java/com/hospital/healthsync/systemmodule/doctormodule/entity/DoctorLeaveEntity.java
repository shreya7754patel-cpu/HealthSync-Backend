package com.hospital.healthsync.systemmodule.doctormodule.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name = "doctor_leave")
public class DoctorLeaveEntity {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


        @NotNull(message = "From date is required")
        private LocalDate fromDate;

        @NotNull(message = "To date is required")
        private LocalDate toDate;

        @NotBlank(message = "Reason is required")
        private String reason;



        @Column(nullable = false)
        private Boolean deleted = false;

       @Enumerated(EnumType.STRING)
       private LeaveStatus status;   //pending,APPROVED, REJECTED



        @ManyToOne
        @JoinColumn(name = "doctor_id")
        private DoctorEntity doctor;


}

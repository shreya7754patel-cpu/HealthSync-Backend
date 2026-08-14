package com.hospital.healthsync.systemmodule.appointmentmodule;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import com.hospital.healthsync.systemmodule.paymentmodule.PaymentEntity;
import com.hospital.healthsync.systemmodule.prescriptionmodule.entity.PrescriptionEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Getter
@Setter
@Table(name="appointments")
public class AppointmentEntity {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private LocalDate appointmentDate;

        private LocalTime appointmentTime;

        private String status;

    @Column(nullable = false)
    private boolean deleted = false;


    @ManyToOne
    @JoinColumn(name = "patient_id")
    private PatientEntity patient;


    @OneToOne(mappedBy = "appointment", fetch = FetchType.LAZY)
    @JsonManagedReference
    private PaymentEntity payment;


    @OneToOne(mappedBy = "appointment", fetch = FetchType.LAZY)
    @JsonManagedReference
    private PrescriptionEntity prescription;

    @ManyToOne
    @JoinColumn(name = "doctor_id")
    private DoctorEntity doctor;
}

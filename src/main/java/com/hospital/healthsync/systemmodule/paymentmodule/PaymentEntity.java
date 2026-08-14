package com.hospital.healthsync.systemmodule.paymentmodule;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
@Entity
@Data
@Table(name = "payment")
public class PaymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Amount is required")
    private Double amount;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method")
    private PaymentMethod paymentMethod;

    @Enumerated(EnumType.STRING)
    @Column(name = "payment_status")
    private PaymentStatus paymentStatus;

    private String transactionId;

    private LocalDate paymentDate;




    @OneToOne
    @JoinColumn(name = "appointment_id", unique = true)
    @JsonBackReference
    private AppointmentEntity appointment;
}





package com.hospital.healthsync.systemmodule.paymentmodule.dto;


import com.hospital.healthsync.systemmodule.paymentmodule.PaymentMethod;
import com.hospital.healthsync.systemmodule.paymentmodule.PaymentStatus;
import lombok.Data;

import java.time.LocalDate;


@Data
public class PaymentResponseDto {


    private Long id;

    private Double amount;

    private PaymentMethod paymentMethod;

    private PaymentStatus paymentStatus;

    private String transactionId;

    private LocalDate paymentDate;

    private Long appointmentId;
}




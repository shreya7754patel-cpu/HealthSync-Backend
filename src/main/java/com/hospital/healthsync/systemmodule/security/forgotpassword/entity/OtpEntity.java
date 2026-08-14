package com.hospital.healthsync.systemmodule.security.forgotpassword.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="otp_details")
public class OtpEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String email;


    @Column(nullable = false)
    private String otp;


    @Column(nullable = false)
    private LocalDateTime expiryTime;


    @Column(nullable = false)
    private boolean verified = false;


    @Column(nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}


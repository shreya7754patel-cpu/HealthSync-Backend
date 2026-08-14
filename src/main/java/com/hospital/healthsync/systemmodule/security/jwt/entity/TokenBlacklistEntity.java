package com.hospital.healthsync.systemmodule.security.jwt.entity;


import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name="blacklist_token")
public class TokenBlacklistEntity {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;


    @Column(nullable = false,length = 500)
    private String token;

    @Column(nullable = false)
    private LocalDateTime createdAt= LocalDateTime.now();



}

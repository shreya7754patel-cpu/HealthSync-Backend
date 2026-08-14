package com.hospital.healthsync.systemmodule.receptionistmodule.entity;


import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="receptionist")
public class ReceptionistEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false)
    private String name;


    @Column(nullable = false)
    private String shift;

    @Column(nullable = false)
    private String counterNumber;

    @Column(nullable = false)
    private boolean deleted = false;

    @OneToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;


}
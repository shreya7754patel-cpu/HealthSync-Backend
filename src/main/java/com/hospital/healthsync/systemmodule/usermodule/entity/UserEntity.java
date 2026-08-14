package com.hospital.healthsync.systemmodule.usermodule.entity;
import com.hospital.healthsync.systemmodule.rolemodule.RoleEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name="users")
public class UserEntity {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,length = 100)
    private String userName;


    @Column(nullable = false,unique = true,length = 100)
    private String email;


    private String password;

    private String mobile;

    private String status;


    @Column(nullable = false)
    private boolean deleted = false;




    @ManyToOne
    @JoinColumn(name = "role_id")
    private RoleEntity role;


}

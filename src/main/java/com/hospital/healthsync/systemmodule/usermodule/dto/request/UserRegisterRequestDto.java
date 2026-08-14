package com.hospital.healthsync.systemmodule.usermodule.dto.request;

import jakarta.persistence.Column;
import lombok.Data;


@Data
public class UserRegisterRequestDto {

    @Column(nullable = false,length = 100)
    private String userName;


    @Column(nullable = false,unique = true,length = 100)
    private String email;


    private String password;
    private String mobile;
    private Long roleId;

}

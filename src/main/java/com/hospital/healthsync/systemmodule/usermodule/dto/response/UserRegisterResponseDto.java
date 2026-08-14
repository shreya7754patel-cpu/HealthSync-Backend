package com.hospital.healthsync.systemmodule.usermodule.dto.response;

import jakarta.persistence.Column;
import lombok.Data;


@Data
public class UserRegisterResponseDto {

    @Column(nullable = false,length = 100)
    private String userName;

    private String mobile;

    private String email;

    private String status;

    private Long roleId;

    private Long  id;
    private String roleName;

}

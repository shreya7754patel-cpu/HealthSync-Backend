package com.hospital.healthsync.systemmodule.rolemodule.dto.response;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;


@Data
public class RoleResponse {


    private Long id;


    @NotBlank(message = "Role name is required")
    @Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
    @Column(name = "role_name", unique = true, nullable = false)
    private String roleName;
    private String description;
}

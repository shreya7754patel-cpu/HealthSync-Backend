package com.hospital.healthsync.systemmodule.rolemodule;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
@Entity
@Table(name="roles")
public class RoleEntity {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;


        @NotBlank(message = "Role name is required")
        @Size(min = 3, max = 30, message = "Role name must be between 3 and 30 characters")
        @Column(name = "role_name", unique = true, nullable = false)
        private String roleName;


        private String description;

    }

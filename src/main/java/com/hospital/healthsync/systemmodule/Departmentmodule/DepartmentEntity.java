package com.hospital.healthsync.systemmodule.Departmentmodule;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;

@Data
@Entity
@Table(name = "department")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Department name is required")
    private String departmentName;

    private String description;

//Relation of Doctor

    @OneToMany(mappedBy = "department")
    @JsonManagedReference
    private List<DoctorEntity> doctors;
}

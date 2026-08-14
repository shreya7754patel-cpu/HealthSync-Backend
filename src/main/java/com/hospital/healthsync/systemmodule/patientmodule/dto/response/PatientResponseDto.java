package com.hospital.healthsync.systemmodule.patientmodule.dto.response;


import lombok.Data;


import java.time.LocalDate;

@Data
public class PatientResponseDto {


    private  String uhid;


    private String name;


    private LocalDate dob;


    private String gender;


    private String address;


    private String bloodGroup;





    //User id
    private Long userId;

}

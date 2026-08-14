package com.hospital.healthsync.systemmodule.receptionistmodule.dto.response;


import lombok.Data;

@Data
public class ReceptionistResponseDto {


    private Long id;

    private Long userId;

    private String name;

    private String shift;

    private String counterNumber;
}

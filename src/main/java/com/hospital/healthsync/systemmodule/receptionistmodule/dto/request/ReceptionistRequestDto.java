package com.hospital.healthsync.systemmodule.receptionistmodule.dto.request;


import lombok.Data;

@Data
public class ReceptionistRequestDto {

    private  Long userId;

    private String name;

    private String shift;

    private String counterNumber;
}

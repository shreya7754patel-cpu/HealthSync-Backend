package com.hospital.healthsync.systemmodule.usermodule.dto.response;

import lombok.Data;

@Data
public class ResetPasswordResponseDto {

    private String email;
    private String message;
}

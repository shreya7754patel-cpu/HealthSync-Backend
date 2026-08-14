package com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request;

import lombok.Data;

@Data
public class ResetPasswordRequestDto {


    private String email;
    private String newPassword;

}

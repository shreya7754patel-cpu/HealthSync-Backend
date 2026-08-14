package com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request;


import lombok.Data;

@Data
public class VerifyOtpRequestDto {

    private String email;

    private String otp;

}

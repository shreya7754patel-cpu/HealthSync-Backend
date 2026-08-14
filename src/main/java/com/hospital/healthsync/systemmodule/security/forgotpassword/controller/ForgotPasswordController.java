package com.hospital.healthsync.systemmodule.security.forgotpassword.controller;

import com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request.ForgotPasswordRequestDto;
import com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request.ResetPasswordRequestDto;
import com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request.VerifyOtpRequestDto;
import com.hospital.healthsync.systemmodule.security.forgotpassword.service.ForgotPasswordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/forgot-password")
public class ForgotPasswordController {

    @Autowired
    private ForgotPasswordService forgotPasswordService;

    @PostMapping("/send-otp")
    public ResponseEntity<String> sendOtp(@RequestBody ForgotPasswordRequestDto request) {

        String response = forgotPasswordService.sendOtp(request.getEmail());

        return ResponseEntity.ok(response);
    }


    //verify otp
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestBody VerifyOtpRequestDto request) {

        String response = forgotPasswordService.verifyOtp(
                request.getEmail(),
                request.getOtp());

        return ResponseEntity.ok(response);
    }



    //reset password
    @PostMapping("/reset-password")
    public ResponseEntity<String> resetPassword(
            @RequestBody ResetPasswordRequestDto request) {


        String response = forgotPasswordService.resetPassword(
                request.getEmail(),
                request.getNewPassword()
        );


        return ResponseEntity.ok(response);
    }


}
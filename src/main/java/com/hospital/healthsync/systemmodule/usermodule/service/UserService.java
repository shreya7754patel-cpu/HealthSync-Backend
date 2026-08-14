package com.hospital.healthsync.systemmodule.usermodule.service;


import com.hospital.healthsync.systemmodule.usermodule.dto.request.LoginRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.LoginResponseDto;
import com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request.ResetPasswordRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.request.UserRegisterRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.ResetPasswordResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.UserRegisterResponseDto;



public interface UserService {



    UserRegisterResponseDto registerUser(UserRegisterRequestDto request);

    LoginResponseDto login(LoginRequestDto request);




    ResetPasswordResponseDto resetPassword(ResetPasswordRequestDto request);

}


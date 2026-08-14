package com.hospital.healthsync.systemmodule.usermodule.service;

import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.rolemodule.RoleEntity;
import com.hospital.healthsync.systemmodule.rolemodule.RoleRepository;
import com.hospital.healthsync.systemmodule.usermodule.dto.request.LoginRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.LoginResponseDto;
import com.hospital.healthsync.systemmodule.security.jwt.jwtt.JwtUtils;
import com.hospital.healthsync.systemmodule.security.forgotpassword.dto.request.ResetPasswordRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.request.UserRegisterRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.ResetPasswordResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.UserRegisterResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // User Register--->

    @Override
    public UserRegisterResponseDto registerUser(UserRegisterRequestDto request) {


//        UserEntity user= userRepository.findByEmail(request.getEmail())
//                .orElseThrow(()->new ResourceNotFoundException("Email not found"));


        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("User already registered. Please login.");
        }


        UserEntity user = new UserEntity();

        user.setUserName(request.getUserName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setMobile(request.getMobile());


        user.setStatus("ACTIVE");
        user.setDeleted(false);

        RoleEntity role = roleRepository.findById(request.getRoleId())
                .orElseThrow(() -> new RuntimeException("Role not found"));

        if (userRepository.existsByMobile(request.getMobile())) {
            throw new RuntimeException("Mobile number already registered.");
        }



        user.setRole(role);


        UserEntity saved = userRepository.save(user);


        return mapToResponse(saved);
    }


    // User Dto Response-->

    private UserRegisterResponseDto mapToResponse(UserEntity user) {


        UserRegisterResponseDto dto =
                new UserRegisterResponseDto();


        dto.setId(user.getId());
        dto.setUserName(user.getUserName());
        dto.setEmail(user.getEmail());
        dto.setMobile(user.getMobile());
        dto.setStatus(user.getStatus());

        if (user.getRole() != null) {
            dto.setRoleId(user.getRole().getId());
            dto.setRoleName(user.getRole().getRoleName());
        }

        return dto;


    }


    //User Login---->

    @Override
    public LoginResponseDto login(LoginRequestDto request) {


        // Check user registered
        UserEntity user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not registered"));


        // Password check
        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new RuntimeException("Invalid Password");
        }


        // JWT Token create
        String token = jwtUtils.generateToken(user.getEmail());


        LoginResponseDto response = new LoginResponseDto();

        response.setToken(token);
        response.setMessage("Login Successfully");


        return response;
    }





    @Override
    public ResetPasswordResponseDto resetPassword(ResetPasswordRequestDto request) {

        UserEntity  user= userRepository.findByEmail(request.getEmail())
                .orElseThrow(()->new ResourceNotFoundException("Email not register"));

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));


        userRepository.save(user);

        ResetPasswordResponseDto response=  new ResetPasswordResponseDto();


        response.setEmail(user.getEmail());
        response.setMessage("Password reset successfully");

        return  response;

    }


}


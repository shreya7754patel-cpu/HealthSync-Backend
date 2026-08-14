package com.hospital.healthsync.systemmodule.usermodule.controller;
import com.hospital.healthsync.systemmodule.security.jwt.service.LogoutService;
import com.hospital.healthsync.systemmodule.usermodule.dto.request.LoginRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.LoginResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.request.UserRegisterRequestDto;
import com.hospital.healthsync.systemmodule.usermodule.dto.response.UserRegisterResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private LogoutService logoutService;



    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> registerUser(@RequestBody UserRegisterRequestDto request) {

        UserRegisterResponseDto userRegisterResponse = userService.registerUser(request);


        return new ResponseEntity<>(userRegisterResponse, HttpStatus.CREATED);
    }


    //Login user---->

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(
            @RequestBody LoginRequestDto request) {

        return ResponseEntity.ok(userService.login(request));
    }




    //Logout User--->
    @PostMapping("/logout")
    public ResponseEntity<String> logout(
            @RequestHeader("Authorization") String authHeader) {

        String response = logoutService.logout(authHeader);

        return new ResponseEntity<>(response, HttpStatus.OK);
    }


}




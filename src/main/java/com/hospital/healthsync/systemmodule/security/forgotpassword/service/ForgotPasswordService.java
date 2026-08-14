package com.hospital.healthsync.systemmodule.security.forgotpassword.service;

import com.hospital.healthsync.systemmodule.security.forgotpassword.entity.OtpEntity;
import com.hospital.healthsync.systemmodule.security.forgotpassword.repository.OtpRepository;
import com.hospital.healthsync.systemmodule.security.forgotpassword.util.OtpUtil;
import com.hospital.healthsync.systemmodule.security.jwt.service.EmailService;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ForgotPasswordService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    @Autowired
    private OtpUtil otpUtil;

    @Autowired
    private PasswordEncoder passwordEncoder;


    public String sendOtp(String email){


        if(!userRepository.existsByEmail(email)){

            throw new RuntimeException("User not found with email");

        }

        String otp= otpUtil.generateOtp();

        OtpEntity otpEntity= new OtpEntity();

        otpEntity.setEmail(email);
        otpEntity.setOtp(otp);
        otpEntity.setVerified(false);
        otpEntity.setCreatedAt(LocalDateTime.now());
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpEntity);



        emailService.sendEmail(email, "HealthSync Password Reset OTP", "Your OTP is: " + otp);



        return "OTP sent successfully";
    }



    //verify otp
    public String verifyOtp(String email, String otp) {

        OtpEntity otpEntity = otpRepository.findTopByEmailOrderByCreatedAtDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));


            if (otpEntity.isVerified()) {
                throw new RuntimeException("OTP already verified");
            }

            if (otpEntity.getExpiryTime().isBefore(LocalDateTime.now())) {
                throw new RuntimeException("OTP has expired");
            }

            otpEntity.setVerified(true);

            otpRepository.save(otpEntity);

            return "OTP verified successfully";
        }


    public String resetPassword(String email, String newPassword) {



        OtpEntity otpEntity = otpRepository.findTopByEmailOrderByCreatedAtDesc(email)
                .orElseThrow(() -> new RuntimeException("OTP not found"));


        if (!otpEntity.isVerified()) {
            throw new RuntimeException("OTP not verified");
        }

        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));


        user.setPassword(passwordEncoder.encode(newPassword));

        userRepository.save(user);

        otpRepository.delete(otpEntity);


        return "Password reset successfully";



    }
}


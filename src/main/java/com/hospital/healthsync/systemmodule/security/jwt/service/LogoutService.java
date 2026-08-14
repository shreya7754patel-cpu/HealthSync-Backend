package com.hospital.healthsync.systemmodule.security.jwt.service;

import com.hospital.healthsync.systemmodule.security.jwt.entity.TokenBlacklistEntity;
import com.hospital.healthsync.systemmodule.security.jwt.repository.TokenBlacklistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogoutService {

    @Autowired
    private TokenBlacklistRepository tokenBlacklistRepository;


    public String logout(String authHeader) {

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            throw new RuntimeException("JWT Token Missing");
        }

        String token = authHeader.substring(7);

        TokenBlacklistEntity blacklistToken = new TokenBlacklistEntity();
        blacklistToken.setToken(token);

        tokenBlacklistRepository.save(blacklistToken);

        return "Logout Successfully";
    }
}

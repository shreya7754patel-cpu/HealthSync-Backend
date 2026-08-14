package com.hospital.healthsync.systemmodule.security.jwt.repository;

import com.hospital.healthsync.systemmodule.security.jwt.entity.TokenBlacklistEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklistEntity, Long> {

    boolean existsByToken(String token);

}

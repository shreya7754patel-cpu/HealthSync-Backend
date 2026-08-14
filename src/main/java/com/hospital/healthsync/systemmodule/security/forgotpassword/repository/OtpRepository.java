package com.hospital.healthsync.systemmodule.security.forgotpassword.repository;

import com.hospital.healthsync.systemmodule.security.forgotpassword.entity.OtpEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.Optional;

@Repository
public interface   OtpRepository extends JpaRepository<OtpEntity, Long> {

    Optional<OtpEntity> findTopByEmailOrderByCreatedAtDesc(String email);



}

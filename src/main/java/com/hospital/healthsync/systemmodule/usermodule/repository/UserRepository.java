package com.hospital.healthsync.systemmodule.usermodule.repository;


import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity,Long> {


    Optional<UserEntity> findByEmail(String email);



    boolean existsByEmail(String email);
    boolean existsByMobile(String mobile);

    Optional <UserEntity> findByUserName(String username);



    //soft delete--->
    List<UserEntity> findByDeletedFalse();

    Optional<UserEntity> findByIdAndDeletedFalse(Long id);



}
package com.hospital.healthsync.systemmodule.security.jwt.service;

import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;


@Service
public class CustomUserDetailsService implements UserDetailsService {


    @Autowired
    private UserRepository userRepository;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {


        //fetch user from database using userRepository
        Optional<UserEntity> user = userRepository.findByEmail(email);

        if(user.isEmpty()){
            throw new UsernameNotFoundException("User not found with email" +email);
        }
        UserEntity saved= user.get();


     return new  org.springframework.security.core.userdetails.User(
            saved.getEmail(),
             saved.getPassword(),
             //Collections.emptyList());

             List.of(new SimpleGrantedAuthority("ROLE_" + saved.getRole().getRoleName())));
}
}

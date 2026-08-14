package com.hospital.healthsync.systemmodule.receptionistmodule.service;


import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.receptionistmodule.dto.request.ReceptionistRequestDto;
import com.hospital.healthsync.systemmodule.receptionistmodule.dto.response.ReceptionistResponseDto;
import com.hospital.healthsync.systemmodule.receptionistmodule.entity.ReceptionistEntity;
import com.hospital.healthsync.systemmodule.receptionistmodule.repository.ReceptionistRepository;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReceptionistServiceImpl implements ReceptionistService {


    @Autowired
    private ReceptionistRepository receptionistRepository;


    @Autowired
    private UserRepository userRepository;

    // Create Receptionist
    @Override
    public ReceptionistResponseDto createReceptionist(
            ReceptionistRequestDto receptionistRequest) {


        UserEntity user = userRepository.findById(receptionistRequest.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));


        ReceptionistEntity receptionist = new ReceptionistEntity();


        receptionist.setUser(user);
        receptionist.setName(receptionistRequest.getName());
        receptionist.setShift(receptionistRequest.getShift());
        receptionist.setCounterNumber(
                receptionistRequest.getCounterNumber()
        );


        ReceptionistEntity savedReceptionist =
                receptionistRepository.save(receptionist);


        return mapToResponse(savedReceptionist);
    }

    // Get All Receptionists
    @Override
    public List<ReceptionistResponseDto> getAllReceptionists() {


        return receptionistRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }


    // Get Receptionist By id
    @Override
    public ReceptionistResponseDto getReceptionistById(Long id) {


        ReceptionistEntity receptionist =
                receptionistRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Receptionist not found"));


        return mapToResponse(receptionist);
    }

    // Update Receptionist
    @Override
    public ReceptionistResponseDto updateReceptionist(
            Long id,
            ReceptionistRequestDto receptionistRequest) {


        ReceptionistEntity receptionist =
                receptionistRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Receptionist not found"));


        if (receptionistRequest.getName() != null) {
            receptionist.setName(
                    receptionistRequest.getName()
            );
        }


        if (receptionistRequest.getShift() != null) {
            receptionist.setShift(
                    receptionistRequest.getShift()
            );
        }


        if (receptionistRequest.getCounterNumber() != null) {
            receptionist.setCounterNumber(
                    receptionistRequest.getCounterNumber()
            );
        }
        ReceptionistEntity updatedReceptionist =
                receptionistRepository.save(receptionist);


        return mapToResponse(updatedReceptionist);

    }


    // Soft Delete Receptionist
    @Override
    public ReceptionistResponseDto deleteReceptionist(Long id) {


        ReceptionistEntity receptionist =
                receptionistRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Receptionist not found"));


        receptionist.setDeleted(true);


        ReceptionistEntity deletedReceptionist =
                receptionistRepository.save(receptionist);


        return mapToResponse(deletedReceptionist);

    }


    // Entity To Response DTO
    private ReceptionistResponseDto mapToResponse(ReceptionistEntity receptionist) {


        ReceptionistResponseDto response = new ReceptionistResponseDto();


        response.setId(receptionist.getId());

        response.setName(receptionist.getName());

        response.setShift(receptionist.getShift());

        response.setCounterNumber(receptionist.getCounterNumber());


        if (receptionist.getUser() != null) {

            response.setUserId(receptionist.getUser().getId());
        }


        return response;

    }
}






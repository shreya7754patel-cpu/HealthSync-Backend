package com.hospital.healthsync.systemmodule.patientmodule.service;


import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientRepository;
import com.hospital.healthsync.systemmodule.patientmodule.dto.request.PatientRequestDto;
import com.hospital.healthsync.systemmodule.patientmodule.dto.response.PatientResponseDto;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PatientServiceImpl implements PatientService {



    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private UserRepository userRepository;



    //Create  patient
    @Override
    public PatientResponseDto createPatient(PatientRequestDto patientRequest) {

        PatientEntity patient = new PatientEntity();


        // User Fetch
        UserEntity user = userRepository.findById(patientRequest.getUserId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));



        // Auto Generate UHID
        patient.setUhid(generateUHID());

        patient.setUser(user);
        patient.setName(patientRequest.getName());
        patient.setDob(patientRequest.getDob());
        patient.setGender(patientRequest.getGender());
        patient.setAddress(patientRequest.getAddress());
        patient.setBloodGroup(patientRequest.getBloodGroup());

        PatientEntity savePatient = patientRepository.save(patient);

        return mapToResponse(savePatient);

    }



    //GetAll patient
    @Override
    public List<PatientResponseDto> getAllPatient() {
        return patientRepository.findByDeletedFalse().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }


    //Get by id
    @Override
    public PatientResponseDto getPatientById(Long id) {
        PatientEntity patient = patientRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with id : " + id));

        return mapToResponse(patient);
    }




    //
    @Override
    public PatientResponseDto patchUpdatePatient(Long id, PatientRequestDto patientRequest) {
        PatientEntity patient = patientRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with id : " + id));


        if(patientRequest.getName() != null) {
            patient.setName(patientRequest.getName());
        }

        if(patientRequest.getDob() !=null){
            patient.setDob(patientRequest.getDob());

        }
        if(patientRequest.getGender() !=null){
            patient.setGender(patientRequest.getGender());
        }

        if(patientRequest.getAddress() !=null) {
            patient.setAddress(patientRequest.getAddress());
        }

        if(patientRequest.getBloodGroup() !=null) {
            patient.setBloodGroup(patientRequest.getBloodGroup());
        }

        PatientEntity updatePatient = patientRepository.save(patient);


        return mapToResponse(updatePatient);


    }

    @Override
    public PatientResponseDto  deletePatient(Long id) {

        PatientEntity patient = patientRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found with id:" + id));
        patient.setDeleted(true);
        PatientEntity deletedPatient = patientRepository.save(patient);


        return mapToResponse(deletedPatient);

    }


    private PatientResponseDto mapToResponse(PatientEntity patient) {

        PatientResponseDto response = new PatientResponseDto();

        response.setUserId(patient.getId());
        response.setUhid(patient.getUhid());
        response.setName(patient.getName());
        response.setDob(patient.getDob());
        response.setGender(patient.getGender());
        response.setAddress(patient.getAddress());
        response.setBloodGroup(patient.getBloodGroup());

        return response;
    }

    private String generateUHID() {
        return "UHID" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 4)
                .toUpperCase();
    }





}
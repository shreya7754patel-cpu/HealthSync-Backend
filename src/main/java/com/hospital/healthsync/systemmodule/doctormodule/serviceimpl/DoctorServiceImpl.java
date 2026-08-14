package com.hospital.healthsync.systemmodule.doctormodule.serviceimpl;

import com.hospital.healthsync.systemmodule.Departmentmodule.DepartmentEntity;
import com.hospital.healthsync.systemmodule.Departmentmodule.DepartmentRepository;
import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorRepository;
import com.hospital.healthsync.systemmodule.doctormodule.service.DoctorService;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientRepository;
import com.hospital.healthsync.systemmodule.usermodule.entity.UserEntity;
import com.hospital.healthsync.systemmodule.usermodule.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream .Collectors;


@Service
public class DoctorServiceImpl implements DoctorService {


    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DoctorRepository  doctorRepository;

    @Autowired
    private PatientRepository patientRepository;



    @Autowired
    private DepartmentRepository departmentRepository;


    //create doctor
    @Override
    public DoctorResponseDto saveDoctor(DoctorRequestDto doctorRequest) {


        UserEntity user = userRepository.findById(doctorRequest.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));


        DepartmentEntity department = departmentRepository.findById(doctorRequest.getDepartmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

        PatientEntity patient = patientRepository.findById(doctorRequest.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));



        DoctorEntity doctor = new DoctorEntity();
        doctor.setName(doctorRequest.getName());
        doctor.setSpecialization(doctorRequest.getSpecialization());
        doctor.setFees(doctorRequest.getFees());
        doctor.setDepartment(department);
        doctor.setPatient(patient);


        doctor.setUser(user);

        DoctorEntity savedDoctor = doctorRepository.save(doctor);

        return mapToResponse(savedDoctor);
    }



    //get All Doctor-->
    @Override
    public List<DoctorResponseDto> getAllDoctors() {

        return doctorRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }



    //Get doctor By Id-->
    @Override
    public DoctorResponseDto getDoctorById(Long id) {

        DoctorEntity doctor = doctorRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        return mapToResponse(doctor);
    }




    //update doctor---->
    @Override
    public DoctorResponseDto updateDoctor(Long id, DoctorRequestDto doctorRequest) {

        DoctorEntity doctor = doctorRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        if (doctorRequest.getName() != null) {
            doctor.setName(doctorRequest.getName());
        }

        if (doctorRequest.getSpecialization() != null) {
            doctor.setSpecialization(doctorRequest.getSpecialization());
        }

        if (doctorRequest.getFees() != null) {
            doctor.setFees(doctorRequest.getFees());
        }

        if (doctorRequest.getDepartmentId() != null) {

            DepartmentEntity department = departmentRepository
                    .findById(doctorRequest.getDepartmentId())
                    .orElseThrow(() -> new ResourceNotFoundException("Department not found"));

            doctor.setDepartment(department);
        }

        DoctorEntity updatedDoctor = doctorRepository.save(doctor);

        return mapToResponse(updatedDoctor);
    }




    //delete doctor--->
    @Override
    public void deleteDoctor(Long id) {

        DoctorEntity doctor = doctorRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

        doctor.setDeleted(true);

        doctorRepository.save(doctor);
    }





    //Response Dto-->
        private DoctorResponseDto mapToResponse (DoctorEntity doctor){

            DoctorResponseDto response = new DoctorResponseDto();

            response.setId(doctor.getId());
            response.setName(doctor.getName());
            response.setSpecialization(doctor.getSpecialization());
            response.setFees(doctor.getFees());

            if (doctor.getDepartment() != null) {
                response.setDepartmentId(doctor.getDepartment().getId());
                response.setDepartmentName(doctor.getDepartment().getDepartmentName());
            }

            if (doctor.getPatient() != null) {
                response.setPatientId(doctor.getPatient().getId());
            }


            return response;
        }
    }

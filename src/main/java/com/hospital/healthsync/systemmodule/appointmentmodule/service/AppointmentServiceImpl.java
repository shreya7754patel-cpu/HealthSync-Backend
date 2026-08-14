package com.hospital.healthsync.systemmodule.appointmentmodule.service;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentEntity;
import com.hospital.healthsync.systemmodule.appointmentmodule.AppointmentRepository;
import com.hospital.healthsync.systemmodule.appointmentmodule.dto.request.AppointmentRequestDto;
import com.hospital.healthsync.systemmodule.appointmentmodule.dto.response.AppointmentResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorRepository;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import com.hospital.healthsync.systemmodule.patientmodule.PatientEntity;
import com.hospital.healthsync.systemmodule.patientmodule.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentServiceImpl implements AppointmentService {


    @Autowired
    private AppointmentRepository appointmentRepository;


    @Autowired
    private DoctorRepository doctorRepository;


    @Autowired
    private PatientRepository patientRepository;

    @Override
    public AppointmentResponseDto createAppointment(AppointmentRequestDto requestDto) {


        PatientEntity patient = patientRepository
                .findByIdAndDeletedFalse(requestDto.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found"));

        DoctorEntity doctor = doctorRepository
                .findByIdAndDeletedFalse(requestDto.getDoctorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found"));

        AppointmentEntity appointment = new AppointmentEntity();

        appointment.setAppointmentDate(requestDto.getAppointmentDate());
        appointment.setAppointmentTime(requestDto.getAppointmentTime());
        appointment.setStatus(requestDto.getStatus());
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setDeleted(false);

        AppointmentEntity saved =
                appointmentRepository.save(appointment);

        return mapToResponse(saved);

    }

    @Override
    public List<AppointmentResponseDto> getAllAppointments() {


        return appointmentRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .toList();

    }


    @Override
    public AppointmentResponseDto getAppointmentById(Long id) {

        AppointmentEntity appointment =
                appointmentRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Appointment not found"));

        return mapToResponse(appointment);
    }

    @Override
    public AppointmentResponseDto updateAppointment(Long id, AppointmentRequestDto requestDto) {
        AppointmentEntity appointment =
                appointmentRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Appointment not found"));

        PatientEntity patient = patientRepository
                .findByIdAndDeletedFalse(requestDto.getPatientId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Patient not found"));

        DoctorEntity doctor = doctorRepository
                .findByIdAndDeletedFalse(requestDto.getDoctorId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Doctor not found"));

        appointment.setAppointmentDate(requestDto.getAppointmentDate());
        appointment.setAppointmentTime(requestDto.getAppointmentTime());
        appointment.setStatus(requestDto.getStatus());
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        AppointmentEntity updated =
                appointmentRepository.save(appointment);

        return mapToResponse(updated);
    }

    @Override
    public String deleteAppointment(Long id) {

        AppointmentEntity appointment =
                appointmentRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Appointment not found"));

        appointment.setDeleted(true);

        appointmentRepository.save(appointment);

        return "Appointment Deleted Successfully";
    }

    @Override
    public List<AppointmentResponseDto> getDoctorAppointments(String email) {
        DoctorEntity doctor =
                doctorRepository.findByUserEmail(email)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Doctor not found"));

        return appointmentRepository
                .findByDoctorIdAndDeletedFalse(doctor.getId())
                .stream()
                .map(this::mapToResponse)
                .toList();

    }


    private AppointmentResponseDto mapToResponse(AppointmentEntity appointment) {

        AppointmentResponseDto response =
                new AppointmentResponseDto();

        response.setId(appointment.getId());
        response.setAppointmentDate(appointment.getAppointmentDate());
        response.setAppointmentTime(appointment.getAppointmentTime());
        response.setStatus(appointment.getStatus());

        if (appointment.getPatient() != null) {
            response.setPatientId(appointment.getPatient().getId());
        }

        if (appointment.getDoctor() != null) {
            response.setDoctorId(appointment.getDoctor().getId());
        }

        return response;
    }
}

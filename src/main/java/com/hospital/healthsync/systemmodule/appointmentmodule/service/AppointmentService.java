package com.hospital.healthsync.systemmodule.appointmentmodule.service;


import com.hospital.healthsync.systemmodule.appointmentmodule.dto.request.AppointmentRequestDto;
import com.hospital.healthsync.systemmodule.appointmentmodule.dto.response.AppointmentResponseDto;

import java.util.List;

public interface AppointmentService {


AppointmentResponseDto createAppointment(AppointmentRequestDto requestDto);

    List<AppointmentResponseDto> getAllAppointments();

    AppointmentResponseDto getAppointmentById(Long id);

    AppointmentResponseDto updateAppointment(Long id, AppointmentRequestDto requestDto);

    String deleteAppointment(Long id);

    List<AppointmentResponseDto> getDoctorAppointments(String email);
}








package com.hospital.healthsync.systemmodule.receptionistmodule.service;

import com.hospital.healthsync.systemmodule.receptionistmodule.dto.request.ReceptionistRequestDto;
import com.hospital.healthsync.systemmodule.receptionistmodule.dto.response.ReceptionistResponseDto;
import jakarta.validation.Valid;

import java.util.List;

public interface ReceptionistService {


    ReceptionistResponseDto createReceptionist(@Valid ReceptionistRequestDto receptionistRequest);

    ReceptionistResponseDto getReceptionistById(Long id);

    List<ReceptionistResponseDto> getAllReceptionists();

    ReceptionistResponseDto updateReceptionist(Long id, ReceptionistRequestDto receptionistRequest);

    ReceptionistResponseDto deleteReceptionist(Long id);

}

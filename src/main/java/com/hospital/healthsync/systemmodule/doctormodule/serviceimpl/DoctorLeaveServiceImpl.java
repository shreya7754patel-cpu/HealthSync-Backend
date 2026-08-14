package com.hospital.healthsync.systemmodule.doctormodule.serviceimpl;
import com.hospital.healthsync.systemmodule.doctormodule.dto.request.DoctorLeaveRequestDto;
import com.hospital.healthsync.systemmodule.doctormodule.dto.response.DoctorLeaveResponseDto;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorEntity;
import com.hospital.healthsync.systemmodule.doctormodule.entity.DoctorLeaveEntity;
import com.hospital.healthsync.systemmodule.doctormodule.entity.LeaveStatus;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorLeaveRepository;
import com.hospital.healthsync.systemmodule.doctormodule.repository.DoctorRepository;
import com.hospital.healthsync.systemmodule.doctormodule.service.DoctorLeaveService;
import com.hospital.healthsync.systemmodule.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class DoctorLeaveServiceImpl implements DoctorLeaveService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private DoctorLeaveRepository doctorLeaveRepository;



    @Override
    public DoctorLeaveResponseDto saveDoctorLeave(DoctorLeaveRequestDto request) {

        DoctorEntity doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));



        DoctorLeaveEntity leave = new DoctorLeaveEntity();

        leave.setFromDate(request.getFromDate());
        leave.setToDate(request.getToDate());
        leave.setReason(request.getReason());
        leave.setStatus(LeaveStatus.PENDING); // Default status
        leave.setDoctor(doctor);

        DoctorLeaveEntity savedLeave = doctorLeaveRepository.save(leave);

        return mapToResponse(savedLeave);
    }

    @Override
    public List<DoctorLeaveResponseDto> getAllDoctorLeave() {
        return doctorLeaveRepository.findByDeletedFalse()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }


    //Get By id-->
    @Override
    public DoctorLeaveResponseDto findLeaveById(Long id) {


        DoctorLeaveEntity doctorLeave=doctorLeaveRepository.findByIdAndDeletedFalse(id)
                .orElseThrow(()-> new ResourceNotFoundException("DoctorLeave not found"));


        return mapToResponse(doctorLeave);
    }

    @Override
    public DoctorLeaveResponseDto updateLeave(Long id, DoctorLeaveRequestDto leaveRequest) {
        DoctorLeaveEntity leaveResponse = doctorLeaveRepository
                .findByIdAndDeletedFalse(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor Leave not found"));

        if (leaveRequest.getFromDate() != null) {
            leaveResponse.setFromDate(leaveRequest.getFromDate());
        }

        if (leaveRequest.getToDate() != null) {
            leaveResponse.setToDate(leaveRequest.getToDate());
        }

        if (leaveRequest.getReason() != null) {
            leaveResponse.setReason(leaveRequest.getReason());
        }

        if (leaveRequest.getDoctorId() != null) {

            DoctorEntity doctor = doctorRepository.findById(leaveRequest.getDoctorId())
                    .orElseThrow(() -> new ResourceNotFoundException("Doctor not found"));

            leaveResponse.setDoctor(doctor);
        }

        DoctorLeaveEntity updatedLeave = doctorLeaveRepository.save(leaveResponse);

        return mapToResponse(updatedLeave);

    }


    // Leave Delete -->
    @Override
    public void deleteLeave(Long id) {
        DoctorLeaveEntity doctorLeave= doctorLeaveRepository.findByIdAndDeletedFalse(id)
                        .orElseThrow(()-> new ResourceNotFoundException("Leave not Found"));

        doctorLeave.setDeleted(true);
         doctorLeaveRepository.save(doctorLeave);


    }


    //DTO response-->
    private DoctorLeaveResponseDto mapToResponse(DoctorLeaveEntity leave) {

        DoctorLeaveResponseDto response = new DoctorLeaveResponseDto();

        response.setId(leave.getId());
        response.setFromDate(leave.getFromDate());
        response.setToDate(leave.getToDate());
        response.setReason(leave.getReason());
        response.setStatus(leave.getStatus());

        if (leave.getDoctor() != null) {
            response.setDoctorId(leave.getDoctor().getId());
            response.setDoctorName(leave.getDoctor().getName());
        }


        return response;
    }
}


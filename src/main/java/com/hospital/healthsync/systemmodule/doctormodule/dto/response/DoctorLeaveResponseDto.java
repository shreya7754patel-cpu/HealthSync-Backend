package com.hospital.healthsync.systemmodule.doctormodule.dto.response;

import com.hospital.healthsync.systemmodule.doctormodule.entity.LeaveStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;

@Data
public class DoctorLeaveResponseDto {

    private Long id;

    @NotNull(message = "From date is required")
    private LocalDate fromDate;

    @NotNull(message = "To date is required")
    private LocalDate toDate;

    @NotBlank(message = "Reason is required")
    private String reason;


    private LeaveStatus status;

    private Long doctorId;
    private String doctorName;


}

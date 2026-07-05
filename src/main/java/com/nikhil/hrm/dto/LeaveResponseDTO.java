package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.LeaveStatus;
import com.nikhil.hrm.entity.LeaveType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class LeaveResponseDTO {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String employeeEmail;
    private LocalDate startDate;
    private LocalDate endDate;
    private int totalDays;
    private LeaveType leaveType;
    private LeaveStatus status;
    private String reason;
    private String rejectionReason;
    private String actionByName;
    private LocalDate appliedOn;
    private LocalDate actionDate;

}


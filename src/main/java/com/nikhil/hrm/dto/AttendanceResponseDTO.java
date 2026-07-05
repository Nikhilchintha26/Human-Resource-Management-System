package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.AttendanceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceResponseDTO {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private LocalDate date;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private Double hoursWorked;
    private AttendanceStatus status;
    private String remarks;
}

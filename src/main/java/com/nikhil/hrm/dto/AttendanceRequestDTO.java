package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.AttendanceStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AttendanceRequestDTO {
    private Long employeeId;
    private LocalDate date;
    private LocalTime clockIn;
    private LocalTime clockOut;
    private AttendanceStatus status;
    private String remarks;
}

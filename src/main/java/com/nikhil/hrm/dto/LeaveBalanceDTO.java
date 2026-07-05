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
public class LeaveBalanceDTO {
    private Long employeeId;
    private String employeeName;
    private int year;
    private int casualTotal;
    private int casualUsed;
    private int casualRemaining;
    private int sickTotal;
    private int sickUsed;
    private int sickRemaining;
    private int annualTotal;
    private int annualUsed;
    private int annualRemaining;
}

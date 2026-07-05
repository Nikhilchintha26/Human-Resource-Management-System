package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.PayrollStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PayrollResponseDTO {
    private Long id;
    private Long employeeId;
    private String employeeName;
    private String departmentName;
    private int month;
    private int year;
    private Double basicSalary;
    private Double allowances;
    private Double deductions;
    private int totalWorkingDays;
    private int presentDays;
    private int unpaidLeaveDays;
    private Double unpaidLeaveDeduction;
    private Double netSalary;
    private PayrollStatus status;
    private LocalDate generatedOn;
    private LocalDate paidOn;
}





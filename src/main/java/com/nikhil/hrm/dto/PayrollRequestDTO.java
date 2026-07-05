package com.nikhil.hrm.dto;

import lombok.Data;

@Data
public class PayrollRequestDTO {
    private Long employeeId;
    private int month;
    private int year;
    private Double allowances;
    private Double deductions;

    private int totalWorkingDays;
}





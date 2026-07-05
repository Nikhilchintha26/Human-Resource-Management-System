package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String designation;
    private LocalDate joiningDate;
    private Double salary;
    private EmployeeStatus status;
    private String departmentName;
    private Long departmentId;

}



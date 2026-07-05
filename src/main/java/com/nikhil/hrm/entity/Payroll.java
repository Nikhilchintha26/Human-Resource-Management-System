package com.nikhil.hrm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "payrolls")
public class Payroll {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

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

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private PayrollStatus status = PayrollStatus.GENERATED;

    private LocalDate generatedOn;
    private LocalDate paidOn;
}

package com.nikhil.hrm.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "leave_balances")
public class LeaveBalance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private int year;

    @Builder.Default
    private int casualTotal = 12;
    @Builder.Default
    private int sickTotal = 12;
    @Builder.Default
    private int annualTotal = 15;

    @Builder.Default
    private int casualUsed = 0;
    @Builder.Default
    private int sickUsed = 0;
    @Builder.Default
    private int annualUsed = 0;

    public int getCasualRemaining() { return casualTotal - casualUsed; }
    public int getSickRemaining() { return sickTotal - sickUsed; }
    public int getAnnualRemaining() { return annualTotal - annualUsed; }
}

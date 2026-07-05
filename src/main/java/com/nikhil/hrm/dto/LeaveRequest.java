package com.nikhil.hrm.dto;

import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.entity.LeaveStatus;
import com.nikhil.hrm.entity.LeaveType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "leave_requests")
public class LeaveRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;

    private LocalDate startDate;
    private LocalDate endDate;
    private int totalDays;

    private String reason;
    private String rejectionReason;

    @Enumerated(EnumType.STRING)
    private LeaveType leaveType;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private LeaveStatus status = LeaveStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "action_by")
    private Employee actionBy;

    private LocalDate appliedOn;
    private LocalDate actionDate;
}

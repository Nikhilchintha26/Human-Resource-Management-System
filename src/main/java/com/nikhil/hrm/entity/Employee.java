package com.nikhil.hrm.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.nikhil.hrm.dto.LeaveRequest;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String firstName;

    @Column(nullable = false)
    private String lastName;

    @Email
    @Column(unique = true, nullable = false)
    private String email;

    private String phoneNumber;
    private String designation;
    private LocalDate joiningDate;
    private Double salary;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private EmployeeStatus status = EmployeeStatus.ACTIVE;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    @OneToOne(mappedBy = "employee")
    @JsonIgnore
    @ToString.Exclude
    private User user;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    @ToString.Exclude
    private List<LeaveRequest> leaveRequests;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    @ToString.Exclude
    private List<Payroll> payrolls;

    @OneToMany(mappedBy = "employee")
    @JsonIgnore
    @ToString.Exclude
    private List<Attendance> attendances;
}

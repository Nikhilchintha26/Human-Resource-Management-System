package com.nikhil.hrm.service;

import com.nikhil.hrm.dto.LeaveRequest;
import com.nikhil.hrm.dto.LeaveRequestDTO;
import com.nikhil.hrm.dto.LeaveResponseDTO;
import com.nikhil.hrm.dto.LeaveBalanceDTO;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.entity.LeaveBalance;

import com.nikhil.hrm.entity.LeaveStatus;
import com.nikhil.hrm.entity.LeaveType;
import com.nikhil.hrm.exception.BadRequestException;
import com.nikhil.hrm.exception.ResourceNotFoundException;
import com.nikhil.hrm.repository.EmployeeRepo;
import com.nikhil.hrm.repository.LeaveBalanceRepo;
import com.nikhil.hrm.repository.LeaveRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LeaveService {

    private final LeaveRepo leaveRepo;
    private final EmployeeRepo employeeRepo;
    private final LeaveBalanceRepo leaveBalanceRepo;

    public LeaveResponseDTO applyLeave(LeaveRequestDTO dto) {

        Employee employee = findEmployee(dto.getEmployeeId());

        if (dto.getEndDate().isBefore(dto.getStartDate())) {
            throw new BadRequestException("End date cannot be before start date");
        }

        int totalDays = (int) ChronoUnit.DAYS.between(
                dto.getStartDate(), dto.getEndDate()) + 1;

        if (dto.getLeaveType() != LeaveType.UNPAID) {
            LeaveBalance balance = leaveBalanceRepo
                    .findByEmployeeId(dto.getEmployeeId())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Leave balance not found for employee"));
            validateBalance(balance, dto.getLeaveType(), totalDays);
        }

        LeaveRequest leave = LeaveRequest.builder()
                .employee(employee)
                .startDate(dto.getStartDate())
                .endDate(dto.getEndDate())
                .totalDays(totalDays)
                .reason(dto.getReason())
                .leaveType(dto.getLeaveType())
                .status(LeaveStatus.PENDING)
                .appliedOn(LocalDate.now())
                .build();

        return mapToDTO(leaveRepo.save(leave));
    }

    public LeaveResponseDTO approveLeave(Long leaveId, Long actionById) {
        LeaveRequest leave = findLeave(leaveId);

        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new BadRequestException("Only PENDING leaves can be approved");
        }

        Employee actionBy = findEmployee(actionById);

        // deduct balance
        if (leave.getLeaveType() != LeaveType.UNPAID) {
            LeaveBalance balance = leaveBalanceRepo
                    .findByEmployeeId(leave.getEmployee().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Leave balance not found"));
            deductBalance(balance, leave.getLeaveType(), leave.getTotalDays());
            leaveBalanceRepo.save(balance);
        }

        leave.setStatus(LeaveStatus.APPROVED);
        leave.setActionBy(actionBy);
        leave.setActionDate(LocalDate.now());
        return mapToDTO(leaveRepo.save(leave));
    }

    public LeaveResponseDTO rejectLeave(Long leaveId, Long actionById, String reason) {
        LeaveRequest leave = findLeave(leaveId);

        if (leave.getStatus() != LeaveStatus.PENDING) {
            throw new BadRequestException("Only PENDING leaves can be rejected");
        }

        Employee actionBy = findEmployee(actionById);
        leave.setStatus(LeaveStatus.REJECTED);
        leave.setRejectionReason(reason);
        leave.setActionBy(actionBy);
        leave.setActionDate(LocalDate.now());
        return mapToDTO(leaveRepo.save(leave));
    }

    public List<LeaveResponseDTO> getLeavesByEmployee(Long employeeId) {
        return leaveRepo.findByEmployeeId(employeeId)
                .stream().map(this::mapToDTO).toList();
    }

    public List<LeaveResponseDTO> getPendingLeaves() {
        return leaveRepo.findByStatus(LeaveStatus.PENDING)
                .stream().map(this::mapToDTO).toList();
    }

    public LeaveBalanceDTO getLeaveBalance(Long employeeId) {
        Employee employee = findEmployee(employeeId);
        LeaveBalance balance = leaveBalanceRepo.findByEmployeeId(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Leave balance not found"));

        return LeaveBalanceDTO.builder()
                .employeeId(employeeId)
                .employeeName(employee.getFirstName() + " " + employee.getLastName())
                .year(balance.getYear())
                .casualTotal(balance.getCasualTotal())
                .casualUsed(balance.getCasualUsed())
                .casualRemaining(balance.getCasualRemaining())
                .sickTotal(balance.getSickTotal())
                .sickUsed(balance.getSickUsed())
                .sickRemaining(balance.getSickRemaining())
                .annualTotal(balance.getAnnualTotal())
                .annualUsed(balance.getAnnualUsed())
                .annualRemaining(balance.getAnnualRemaining())
                .build();
    }

    private void validateBalance(LeaveBalance balance, LeaveType type, int days) {
        int remaining = switch (type) {
            case CASUAL -> balance.getCasualRemaining();
            case SICK -> balance.getSickRemaining();
            case ANNUAL -> balance.getAnnualRemaining();
            default -> Integer.MAX_VALUE;
        };
        if (days > remaining) {
            throw new BadRequestException("Insufficient " + type
                    + " leave balance. Available: " + remaining + " days, Requested: " + days);
        }
    }

    private void deductBalance(LeaveBalance balance, LeaveType type, int days) {
        switch (type) {
            case CASUAL -> balance.setCasualUsed(balance.getCasualUsed() + days);
            case SICK -> balance.setSickUsed(balance.getSickUsed() + days);
            case ANNUAL -> balance.setAnnualUsed(balance.getAnnualUsed() + days);
        }
    }

    private Employee findEmployee(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
    }

    private LeaveRequest findLeave(Long id) {
        return leaveRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found: " + id));
    }

    private LeaveResponseDTO mapToDTO(LeaveRequest leave) {
        return LeaveResponseDTO.builder()
                .id(leave.getId())
                .employeeId(leave.getEmployee().getId())
                .employeeName(leave.getEmployee().getFirstName()
                        + " " + leave.getEmployee().getLastName())
                .employeeEmail(leave.getEmployee().getEmail())
                .startDate(leave.getStartDate())
                .endDate(leave.getEndDate())
                .totalDays(leave.getTotalDays())
                .leaveType(leave.getLeaveType())
                .status(leave.getStatus())
                .reason(leave.getReason())
                .rejectionReason(leave.getRejectionReason())
                .actionByName(leave.getActionBy() != null
                        ? leave.getActionBy().getFirstName() + " " + leave.getActionBy().getLastName()
                        : null)
                .appliedOn(leave.getAppliedOn())
                .actionDate(leave.getActionDate())
                .build();
    }
}

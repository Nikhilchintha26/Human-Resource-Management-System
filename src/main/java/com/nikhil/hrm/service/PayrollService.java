package com.nikhil.hrm.service;

import com.nikhil.hrm.dto.PayrollRequestDTO;
import com.nikhil.hrm.dto.PayrollResponseDTO;
import com.nikhil.hrm.entity.*;
import com.nikhil.hrm.exception.BadRequestException;
import com.nikhil.hrm.exception.ResourceNotFoundException;
import com.nikhil.hrm.repository.AttendanceRepo;
import com.nikhil.hrm.repository.EmployeeRepo;
import com.nikhil.hrm.repository.LeaveRepo;
import com.nikhil.hrm.repository.PayrollRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PayrollService {

    private final PayrollRepo payrollRepo;
    private final EmployeeRepo employeeRepo;
    private final AttendanceRepo attendanceRepo;
    private final LeaveRepo leaveRepo;

    public PayrollResponseDTO generatePayroll(PayrollRequestDTO dto) {

        if (payrollRepo.existsByEmployeeIdAndMonthAndYear(
                dto.getEmployeeId(), dto.getMonth(), dto.getYear())) {
            throw new BadRequestException("Payroll already generated for " +
                    dto.getMonth() + "/" + dto.getYear());
        }

        Employee employee = employeeRepo.findById(dto.getEmployeeId())
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        List<Attendance> attendances = attendanceRepo
                .findByEmployeeIdAndMonthAndYear(
                        dto.getEmployeeId(), dto.getMonth(), dto.getYear());

        int presentDays = (int) attendances.stream()
                .filter(a -> a.getStatus() == AttendanceStatus.PRESENT)
                .count();

        int halfDays = (int) attendances.stream()
                .filter(a -> a.getStatus() == AttendanceStatus.HALF_DAY)
                .count();

        int unpaidLeaveDays = leaveRepo.findApprovedUnpaidLeaveDays(
                dto.getEmployeeId(), dto.getMonth(), dto.getYear());

        int totalWorkingDays = dto.getTotalWorkingDays() > 0 ? dto.getTotalWorkingDays() : 26;

        double basic = employee.getSalary();
        double perDay = basic / totalWorkingDays;

        double unpaidDeduction = perDay * unpaidLeaveDays;
        double halfDayDeduction = (perDay / 2) * halfDays;

        double allowances = dto.getAllowances() != null ? dto.getAllowances() : 0;
        double manualDeductions = dto.getDeductions() != null ? dto.getDeductions() : 0;
        double totalDeductions = manualDeductions + unpaidDeduction + halfDayDeduction;

        double netSalary = Math.max(0, basic + allowances - totalDeductions);

        Payroll payroll = Payroll.builder()
                .employee(employee)
                .month(dto.getMonth())
                .year(dto.getYear())
                .basicSalary(basic)
                .allowances(allowances)
                .deductions(totalDeductions)
                .totalWorkingDays(totalWorkingDays)
                .presentDays(presentDays + halfDays)
                .unpaidLeaveDays(unpaidLeaveDays)
                .unpaidLeaveDeduction(unpaidDeduction + halfDayDeduction)
                .netSalary(netSalary)
                .status(PayrollStatus.GENERATED)
                .generatedOn(LocalDate.now())
                .build();

        return mapToDTO(payrollRepo.save(payroll));
    }

    public PayrollResponseDTO markAsPaid(Long id) {
        Payroll payroll = payrollRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payroll not found: " + id));
        if (payroll.getStatus() == PayrollStatus.PAID) {
            throw new BadRequestException("Payroll already marked as paid");
        }
        payroll.setStatus(PayrollStatus.PAID);
        payroll.setPaidOn(LocalDate.now());
        return mapToDTO(payrollRepo.save(payroll));
    }

    public List<PayrollResponseDTO> getByEmployee(Long employeeId) {
        return payrollRepo.findByEmployeeId(employeeId)
                .stream().map(this::mapToDTO).toList();
    }

    public List<PayrollResponseDTO> getByMonth(int month, int year) {
        return payrollRepo.findByMonthAndYear(month, year)
                .stream().map(this::mapToDTO).toList();
    }

    private PayrollResponseDTO mapToDTO(Payroll p) {
        return PayrollResponseDTO.builder()
                .id(p.getId())
                .employeeId(p.getEmployee().getId())
                .employeeName(p.getEmployee().getFirstName() + " " + p.getEmployee().getLastName())
                .departmentName(p.getEmployee().getDepartment() != null
                        ? p.getEmployee().getDepartment().getName() : null)
                .month(p.getMonth())
                .year(p.getYear())
                .basicSalary(p.getBasicSalary())
                .allowances(p.getAllowances())
                .deductions(p.getDeductions())
                .totalWorkingDays(p.getTotalWorkingDays())
                .presentDays(p.getPresentDays())
                .unpaidLeaveDays(p.getUnpaidLeaveDays())
                .unpaidLeaveDeduction(p.getUnpaidLeaveDeduction())
                .netSalary(p.getNetSalary())
                .status(p.getStatus())
                .generatedOn(p.getGeneratedOn())
                .paidOn(p.getPaidOn())
                .build();
    }
}

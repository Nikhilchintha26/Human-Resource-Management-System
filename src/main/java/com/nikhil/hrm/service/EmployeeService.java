package com.nikhil.hrm.service;

import com.nikhil.hrm.dto.EmployeeDTO;
import com.nikhil.hrm.entity.Department;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.entity.EmployeeStatus;
import com.nikhil.hrm.entity.LeaveBalance;
import com.nikhil.hrm.exception.ResourceNotFoundException;
import com.nikhil.hrm.repository.DepartmentRepo;
import com.nikhil.hrm.repository.EmployeeRepo;
import com.nikhil.hrm.repository.LeaveBalanceRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepo employeeRepo;
    private final DepartmentRepo departmentRepo;
    private final LeaveBalanceRepo leaveBalanceRepo;

    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepo.findAll().stream().map(this::mapToDTO).toList();
    }

    public EmployeeDTO getEmployeeById(Long id) {
        return mapToDTO(findById(id));
    }

    public EmployeeDTO addEmployee(Employee employee) {
        employee.setStatus(EmployeeStatus.ACTIVE);
        Employee saved = employeeRepo.save(employee);

        // auto create leave balance for new employee
        LeaveBalance balance = LeaveBalance.builder()
                .employee(saved)
                .year(Year.now().getValue())
                .build();
        leaveBalanceRepo.save(balance);

        return mapToDTO(saved);
    }

    public EmployeeDTO updateEmployee(Employee employee) {
        findById(employee.getId()); // validate exists
        return mapToDTO(employeeRepo.save(employee));
    }

    public void deleteEmployee(Long id) {
        findById(id);
        employeeRepo.deleteById(id);
    }

    public EmployeeDTO assignDepartment(Long employeeId, Long deptId) {
        Employee employee = findById(employeeId);
        Department department = departmentRepo.findById(deptId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + deptId));
        employee.setDepartment(department);
        return mapToDTO(employeeRepo.save(employee));
    }

    public EmployeeDTO deactivateEmployee(Long id) {
        Employee employee = findById(id);
        employee.setStatus(EmployeeStatus.INACTIVE);
        return mapToDTO(employeeRepo.save(employee));
    }

    public List<EmployeeDTO> getActiveEmployees() {
        return employeeRepo.findByStatus(EmployeeStatus.ACTIVE)
                .stream().map(this::mapToDTO).toList();
    }

    private Employee findById(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + id));
    }

    private EmployeeDTO mapToDTO(Employee e) {
        return EmployeeDTO.builder()
                .id(e.getId())
                .firstName(e.getFirstName())
                .lastName(e.getLastName())
                .email(e.getEmail())
                .phoneNumber(e.getPhoneNumber())
                .designation(e.getDesignation())
                .joiningDate(e.getJoiningDate())
                .salary(e.getSalary())
                .status(e.getStatus())
                .departmentId(e.getDepartment() != null ? e.getDepartment().getId() : null)
                .departmentName(e.getDepartment() != null ? e.getDepartment().getName() : null)
                .build();
    }
}

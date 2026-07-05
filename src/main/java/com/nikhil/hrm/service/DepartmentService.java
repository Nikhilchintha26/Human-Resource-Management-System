package com.nikhil.hrm.service;

import com.nikhil.hrm.entity.Department;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.exception.ResourceNotFoundException;
import com.nikhil.hrm.repository.DepartmentRepo;
import com.nikhil.hrm.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepo departmentRepo;
    private final EmployeeRepo employeeRepo;

    public Department create(Department department) {
        return departmentRepo.save(department);
    }

    public List<Department> getAll() {
        return departmentRepo.findAll();
    }

    public Department getById(Long id) {
        return departmentRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Department not found with id: " + id));
    }

    public Department assignManager(Long deptId, Long managerId) {
        Department dept = getById(deptId);
        Employee manager = employeeRepo.findById(managerId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Employee not found with id: " + managerId));
        dept.setManager(manager);
        return departmentRepo.save(dept);
    }

    public List<Employee> getEmployeesByDept(Long deptId) {
        getById(deptId); // validate
        return employeeRepo.findByDepartmentId(deptId);
    }

    public void delete(Long id) {
        getById(id);
        departmentRepo.deleteById(id);
    }
}

package com.nikhil.hrm.repository;

import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.entity.EmployeeStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long> {
    List<Employee> findByDepartmentId(Long departmentId);

    List<Employee> findByStatus(EmployeeStatus status);

    Optional<Employee> findByEmail(String email);
}

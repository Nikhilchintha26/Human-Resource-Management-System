package com.nikhil.hrm.repository;

import com.nikhil.hrm.entity.Payroll;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PayrollRepo extends JpaRepository<Payroll, Long> {
    List<Payroll> findByEmployeeId(Long employeeId);
    List<Payroll> findByMonthAndYear(int month, int year);
    boolean existsByEmployeeIdAndMonthAndYear(Long employeeId, int month, int year);
}




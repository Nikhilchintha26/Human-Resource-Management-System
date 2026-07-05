package com.nikhil.hrm.repository;

import com.nikhil.hrm.entity.LeaveBalance;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface LeaveBalanceRepo extends JpaRepository<LeaveBalance, Integer> {
    Optional<LeaveBalance> findByEmployeeIdAndYear(Long employeeId, int year);

    Optional<LeaveBalance> findByEmployeeId(Long employeeId);
}

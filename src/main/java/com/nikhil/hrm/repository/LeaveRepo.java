package com.nikhil.hrm.repository;


import com.nikhil.hrm.dto.LeaveRequest;
import com.nikhil.hrm.entity.LeaveStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LeaveRepo extends JpaRepository<LeaveRequest,Long> {

    List<LeaveRequest> findByEmployeeId(Long employeeId);

    List<LeaveRequest> findByStatus(LeaveStatus status);

    List<LeaveRequest> findByEmployeeIdAndStatus(Long employeeId, LeaveStatus status);

    @Query("SELECT COALESCE(SUM(l.totalDays), 0) FROM LeaveRequest l " +
            "WHERE l.employee.id = :employeeId " +
            "AND l.leaveType = 'UNPAID' " +
            "AND l.status = 'APPROVED' " +
            "AND MONTH(l.startDate) = :month " +
            "AND YEAR(l.startDate) = :year")
    int findApprovedUnpaidLeaveDays(@Param("employeeId") Long employeeId,
                                    @Param("month") int month,
                                    @Param("year") int year);
}



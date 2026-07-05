package com.nikhil.hrm.repository;

import com.nikhil.hrm.entity.Attendance;
import com.nikhil.hrm.entity.AttendanceStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepo extends JpaRepository<Attendance,Long> {

    List<Attendance> findByEmployeeId(Long employeeId);

    Optional<Attendance> findByEmployeeIdAndDate(Long employeeId, LocalDate date);

    @Query("SELECT a FROM Attendance a WHERE a.employee.id = :empId " +
            "AND MONTH(a.date) = :month AND YEAR(a.date) = :year")
    List<Attendance> findByEmployeeIdAndMonthAndYear(
            @Param("empId") Long empId,
            @Param("month") int month,
            @Param("year") int year);

    @Query("SELECT a FROM Attendance a WHERE MONTH(a.date) = :month " +
            "AND YEAR(a.date) = :year")
    List<Attendance> findByMonthAndYear(
            @Param("month") int month,
            @Param("year") int year);

    List<Attendance> findByDate(LocalDate date);

    List<Attendance> findByDateAndStatus(LocalDate date, AttendanceStatus status);

}

package com.nikhil.hrm.service;

import com.nikhil.hrm.dto.AttendanceRequestDTO;
import com.nikhil.hrm.dto.AttendanceResponseDTO;
import com.nikhil.hrm.entity.Attendance;
import com.nikhil.hrm.entity.AttendanceStatus;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.exception.BadRequestException;
import com.nikhil.hrm.exception.ResourceNotFoundException;
import com.nikhil.hrm.repository.AttendanceRepo;
import com.nikhil.hrm.repository.EmployeeRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AttendanceService {

    private final AttendanceRepo attendanceRepo;
    private final EmployeeRepo employeeRepo;

    public AttendanceResponseDTO clockIn(Long employeeId) {
        Employee employee = findEmployee(employeeId);

        if (attendanceRepo.findByEmployeeIdAndDate(employeeId, LocalDate.now()).isPresent()) {
            throw new BadRequestException("Already clocked in today");
        }

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .date(LocalDate.now())
                .clockIn(LocalTime.now())
                .status(AttendanceStatus.PRESENT)
                .build();

        return mapToDTO(attendanceRepo.save(attendance));
    }

    public AttendanceResponseDTO clockOut(Long employeeId) {
        Attendance attendance = attendanceRepo
                .findByEmployeeIdAndDate(employeeId, LocalDate.now())
                .orElseThrow(() -> new BadRequestException("No clock-in found for today"));

        if (attendance.getClockOut() != null) {
            throw new BadRequestException("Already clocked out today");
        }

        LocalTime clockOut = LocalTime.now();
        double hours = ChronoUnit.MINUTES.between(attendance.getClockIn(), clockOut) / 60.0;

        attendance.setClockOut(clockOut);
        attendance.setHoursWorked(Math.round(hours * 10.0) / 10.0);

        if (hours < 4) {
            attendance.setStatus(AttendanceStatus.HALF_DAY);
        }

        return mapToDTO(attendanceRepo.save(attendance));
    }

    public AttendanceResponseDTO markAttendance(AttendanceRequestDTO dto) {
        Employee employee = findEmployee(dto.getEmployeeId());

        attendanceRepo.findByEmployeeIdAndDate(dto.getEmployeeId(), dto.getDate())
                .ifPresent(a -> { throw new BadRequestException(
                        "Attendance already marked for this date"); });

        double hoursWorked = 0;
        if (dto.getClockIn() != null && dto.getClockOut() != null) {
            hoursWorked = ChronoUnit.MINUTES.between(dto.getClockIn(), dto.getClockOut()) / 60.0;
            hoursWorked = Math.round(hoursWorked * 10.0) / 10.0;
        }

        Attendance attendance = Attendance.builder()
                .employee(employee)
                .date(dto.getDate())
                .clockIn(dto.getClockIn())
                .clockOut(dto.getClockOut())
                .hoursWorked(hoursWorked)
                .status(dto.getStatus())
                .remarks(dto.getRemarks())
                .build();

        return mapToDTO(attendanceRepo.save(attendance));
    }

    public List<AttendanceResponseDTO> getByEmployee(Long employeeId) {
        return attendanceRepo.findByEmployeeId(employeeId)
                .stream().map(this::mapToDTO).toList();
    }

    public List<AttendanceResponseDTO> getMonthlyReport(Long employeeId, int month, int year) {
        return attendanceRepo.findByEmployeeIdAndMonthAndYear(employeeId, month, year)
                .stream().map(this::mapToDTO).toList();
    }

    public List<AttendanceResponseDTO> getTodayAttendance() {
        return attendanceRepo.findByDate(LocalDate.now())
                .stream().map(this::mapToDTO).toList();
    }

    public List<AttendanceResponseDTO> getAbsentToday() {
        return attendanceRepo.findByDateAndStatus(LocalDate.now(), AttendanceStatus.ABSENT)
                .stream().map(this::mapToDTO).toList();
    }

    private Employee findEmployee(Long id) {
        return employeeRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found: " + id));
    }

    private AttendanceResponseDTO mapToDTO(Attendance a) {
        return AttendanceResponseDTO.builder()
                .id(a.getId())
                .employeeId(a.getEmployee().getId())
                .employeeName(a.getEmployee().getFirstName() + " " + a.getEmployee().getLastName())
                .date(a.getDate())
                .clockIn(a.getClockIn())
                .clockOut(a.getClockOut())
                .hoursWorked(a.getHoursWorked())
                .status(a.getStatus())
                .remarks(a.getRemarks())
                .build();
    }
}

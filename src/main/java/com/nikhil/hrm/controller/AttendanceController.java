package com.nikhil.hrm.controller;

import com.nikhil.hrm.dto.AttendanceRequestDTO;
import com.nikhil.hrm.dto.AttendanceResponseDTO;
import com.nikhil.hrm.service.AttendanceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/clockin/{employeeId}")
    public ResponseEntity<AttendanceResponseDTO> clockIn(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.clockIn(employeeId));
    }

    @PutMapping("/clockout/{employeeId}")
    public ResponseEntity<AttendanceResponseDTO> clockOut(@PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.clockOut(employeeId));
    }

    @PostMapping("/mark")
    public ResponseEntity<AttendanceResponseDTO> mark(
            @RequestBody AttendanceRequestDTO dto) {
        return ResponseEntity.ok(attendanceService.markAttendance(dto));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<AttendanceResponseDTO>> getByEmployee(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(attendanceService.getByEmployee(employeeId));
    }

    @GetMapping("/report/{employeeId}")
    public ResponseEntity<List<AttendanceResponseDTO>> getMonthlyReport(
            @PathVariable Long employeeId,
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(attendanceService.getMonthlyReport(employeeId, month, year));
    }

    @GetMapping("/today")
    public ResponseEntity<List<AttendanceResponseDTO>> getToday() {
        return ResponseEntity.ok(attendanceService.getTodayAttendance());
    }

    @GetMapping("/absent/today")
    public ResponseEntity<List<AttendanceResponseDTO>> getAbsentToday() {
        return ResponseEntity.ok(attendanceService.getAbsentToday());
    }
}

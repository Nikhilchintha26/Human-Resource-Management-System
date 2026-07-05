package com.nikhil.hrm.controller;

import com.nikhil.hrm.dto.LeaveBalanceDTO;
import com.nikhil.hrm.dto.LeaveRequestDTO;
import com.nikhil.hrm.dto.LeaveResponseDTO;
import com.nikhil.hrm.service.LeaveService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leaves")
@RequiredArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping("/apply")
    public ResponseEntity<LeaveResponseDTO> apply(
            @Valid @RequestBody LeaveRequestDTO dto) {
        return ResponseEntity.ok(leaveService.applyLeave(dto));
    }

    @PutMapping("/approve/{leaveId}")
    public ResponseEntity<LeaveResponseDTO> approve(
            @PathVariable Long leaveId,
            @RequestParam Long actionById) {
        return ResponseEntity.ok(leaveService.approveLeave(leaveId, actionById));
    }

    @PutMapping("/reject/{leaveId}")
    public ResponseEntity<LeaveResponseDTO> reject(
            @PathVariable Long leaveId,
            @RequestParam Long actionById,
            @RequestParam String reason) {
        return ResponseEntity.ok(leaveService.rejectLeave(leaveId, actionById, reason));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<LeaveResponseDTO>> getByEmployee(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(leaveService.getLeavesByEmployee(employeeId));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<LeaveResponseDTO>> getPending() {
        return ResponseEntity.ok(leaveService.getPendingLeaves());
    }

    @GetMapping("/balance/{employeeId}")
    public ResponseEntity<LeaveBalanceDTO> getBalance(@PathVariable Long employeeId) {
        return ResponseEntity.ok(leaveService.getLeaveBalance(employeeId));
    }
}

package com.nikhil.hrm.controller;

import com.nikhil.hrm.dto.PayrollRequestDTO;
import com.nikhil.hrm.dto.PayrollResponseDTO;
import com.nikhil.hrm.service.PayrollService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payroll")
@RequiredArgsConstructor
public class PayrollController {

    private final PayrollService payrollService;

    @PostMapping("/generate")
    public ResponseEntity<PayrollResponseDTO> generate(
            @RequestBody PayrollRequestDTO dto) {
        return ResponseEntity.ok(payrollService.generatePayroll(dto));
    }

    @PutMapping("/pay/{id}")
    public ResponseEntity<PayrollResponseDTO> markPaid(@PathVariable Long id) {
        return ResponseEntity.ok(payrollService.markAsPaid(id));
    }

    @GetMapping("/employee/{employeeId}")
    public ResponseEntity<List<PayrollResponseDTO>> getByEmployee(
            @PathVariable Long employeeId) {
        return ResponseEntity.ok(payrollService.getByEmployee(employeeId));
    }

    @GetMapping("/month")
    public ResponseEntity<List<PayrollResponseDTO>> getByMonth(
            @RequestParam int month,
            @RequestParam int year) {
        return ResponseEntity.ok(payrollService.getByMonth(month, year));
    }
}

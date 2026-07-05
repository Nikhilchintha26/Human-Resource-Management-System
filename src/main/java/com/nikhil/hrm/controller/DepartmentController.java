package com.nikhil.hrm.controller;

import com.nikhil.hrm.entity.Department;
import com.nikhil.hrm.entity.Employee;
import com.nikhil.hrm.service.DepartmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<Department> create(@RequestBody Department department) {
        return ResponseEntity.ok(departmentService.create(department));
    }

    @GetMapping
    public ResponseEntity<List<Department>> getAll() {
        return ResponseEntity.ok(departmentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Department> getById(@PathVariable Long id) {
        return ResponseEntity.ok(departmentService.getById(id));
    }

    @PutMapping("/{deptId}/manager/{managerId}")
    public ResponseEntity<Department> assignManager(
            @PathVariable Long deptId,
            @PathVariable Long managerId) {
        return ResponseEntity.ok(departmentService.assignManager(deptId, managerId));
    }

    @GetMapping("/{deptId}/employees")
    public ResponseEntity<List<Employee>> getEmployees(@PathVariable Long deptId) {
        return ResponseEntity.ok(departmentService.getEmployeesByDept(deptId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        departmentService.delete(id);
        return ResponseEntity.ok("Department deleted successfully");
    }
}

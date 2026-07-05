package com.nikhil.hrm.repository;


import com.nikhil.hrm.entity.Department;
import com.nikhil.hrm.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepo extends JpaRepository<Department,Long> {
//    List<Employee> FindEmployeesByDept(Long deptId);
}

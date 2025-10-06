package com.jobplatform.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.EmployeeDTO;
import com.jobplatform.Entity.Employee;
import com.jobplatform.Service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    // ✅ Save or Update Employee
    @PostMapping("/save")
    public ResponseEntity<Employee> saveEmployee(@RequestBody EmployeeDTO dto) {
        Employee saved = employeeService.createOrUpdateEmployee(dto);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get Employee by Email
    @GetMapping("/{email}")
    public ResponseEntity<Employee> getEmployee(@PathVariable String email) {
        Employee employee = employeeService.getEmployeeByEmail(email);
        return ResponseEntity.ok(employee);
    }
}

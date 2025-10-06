package com.jobplatform.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.jobplatform.DTO.EmployeeDTO;
import com.jobplatform.Entity.Employee;
import com.jobplatform.Entity.User;
import com.jobplatform.Repository.EmployeeRepository;
import com.jobplatform.Repository.UserRepository;

@Service
@Transactional
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Save or Update Employee
    public Employee createOrUpdateEmployee(EmployeeDTO dto) {
        // Get logged-in user email
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        // Fetch User entity
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Logged-in user not found"));

        // Check if Employee already exists by email
        Employee employee = employeeRepository.findByEmail(dto.getEmail())
                .orElse(new Employee());

        // Set employee properties
        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setPhone(dto.getPhone());
        employee.setQualification(dto.getQualification());
        employee.setCollegeName(dto.getCollegeName());
        employee.setPassoutYear(dto.getPassoutYear());
        employee.setBranch(dto.getBranch());
        employee.setResumeUrl(dto.getResumeUrl());
        employee.setUser(user); // ✅ Assign logged-in user

        // Save and return
        return employeeRepository.save(employee);
    }

    // ✅ Get Employee by Email (throws exception if not found)
    public Employee getEmployeeByEmail(String email) {
        return employeeRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Employee not found with email: " + email));
    }
}

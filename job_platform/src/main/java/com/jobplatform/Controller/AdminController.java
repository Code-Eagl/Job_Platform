package com.jobplatform.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.AdminDTO;
import com.jobplatform.Enum.Role;
import com.jobplatform.Service.AdminService;

@RestController
@RequestMapping("/api/admins")
public class AdminController {

    @Autowired
    private AdminService adminService;

    // ✅ Save or Update Admin
    @PostMapping("/save")
    public ResponseEntity<AdminDTO> saveAdmin(@RequestBody AdminDTO dto) {
        AdminDTO saved = adminService.createOrUpdateAdmin(dto);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get Admin by ID
    @GetMapping("/{id}")
    public ResponseEntity<AdminDTO> getAdminById(@PathVariable Long id) {
        AdminDTO admin = adminService.getAdminById(id);
        return ResponseEntity.ok(admin);
    }

    // ✅ Get All Admins
    @GetMapping("/all")
    public ResponseEntity<List<AdminDTO>> getAllAdmins() {
        return ResponseEntity.ok(adminService.getAllAdmins());
    }

    // ✅ Get Admins by Role
    @GetMapping("/role")
    public ResponseEntity<List<AdminDTO>> getAdminsByRole(@RequestParam Role role) {
        return ResponseEntity.ok(adminService.getAdminsByRole(role));
    }
}

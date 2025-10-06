package com.jobplatform.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobplatform.DTO.AdminDTO;
import com.jobplatform.Entity.Admin;
import com.jobplatform.Enum.Role;
import com.jobplatform.Repository.AdminRepository;
import com.jobplatform.Repository.UserRepository;


@Service
@Transactional

public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private UserRepository userRepository;

    // ✅ Save or Update Admin
    public AdminDTO createOrUpdateAdmin(AdminDTO dto) {
        Admin admin;

        if (dto.getId() != null) {
            // Update existing admin
            admin = adminRepository.findById(dto.getId())
                    .orElseThrow(() -> new RuntimeException("Admin not found with ID: " + dto.getId()));
        } else {
            // Create new admin
            admin = new Admin();
        }

        admin.setEmail(dto.getEmail());
        admin.setRole(dto.getRole());
        admin.setActive(dto.isActive());

        // Optional: assign logged-in user if needed
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        userRepository.findByEmail(email).ifPresent(admin::setUser);

        Admin saved = adminRepository.save(admin);
        return toDTO(saved);
    }

    // ✅ Get Admin by ID
    public AdminDTO getAdminById(Long id) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with ID: " + id));
        return toDTO(admin);
    }

    // ✅ Get All Admins
    public List<AdminDTO> getAllAdmins() {
        return adminRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    // ✅ Get Admins by Role
    public List<AdminDTO> getAdminsByRole(Role role) {
        return adminRepository.findByRole(role).stream()
                .map(this::toDTO)
                .toList();
    }

    // ✅ Convert entity to DTO
    private AdminDTO toDTO(Admin admin) {
        return AdminDTO.builder()
                .id(admin.getId())
                .email(admin.getEmail())
                .role(admin.getRole())
                .active(admin.isActive())
                .build();
    }
}

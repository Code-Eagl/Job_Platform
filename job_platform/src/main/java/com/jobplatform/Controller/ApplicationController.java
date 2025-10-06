package com.jobplatform.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.ApplicationDTO;
import com.jobplatform.DTO.ApplicationResponseDTO;
import com.jobplatform.Entity.Application;
import com.jobplatform.Enum.ApplicationStatus;
import com.jobplatform.Service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@CrossOrigin("*")
public class ApplicationController {

     private final ApplicationService applicationService;

        @PostMapping("/apply")
        public ResponseEntity<ApplicationResponseDTO> applyForJob(@RequestBody ApplicationDTO dto) {
            ApplicationResponseDTO response = applicationService.applyForJob(dto);
            return ResponseEntity.ok(response);
        }
    


        @GetMapping("/employee/{employeeId}")
        public ResponseEntity<List<Application>> getEmployeeApplications(@PathVariable Long employeeId) {
            return ResponseEntity.ok(applicationService.getApplicationsByEmployee(employeeId));
        }

        @GetMapping("/recruiter/{recruiterId}")
        public ResponseEntity<List<Application>> getRecruiterApplications(@PathVariable Long recruiterId) {
            return ResponseEntity.ok(applicationService.getApplicationsForRecruiter(recruiterId));
        }

        @PutMapping("/{applicationId}/status")
        public ResponseEntity<Application> updateStatus(@PathVariable Long applicationId,
                                                        @RequestParam ApplicationStatus status) {
            return ResponseEntity.ok(applicationService.updateApplicationStatus(applicationId, status));
        }

        @DeleteMapping("/{applicationId}")
        public ResponseEntity<String> withdrawApplication(@PathVariable Long applicationId) {
            return ResponseEntity.ok(applicationService.withdrawApplication(applicationId));
        }
    }

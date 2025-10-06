package com.jobplatform.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.RecruitorDTO;
import com.jobplatform.Entity.Recruiter;
import com.jobplatform.Service.RecruitorService;

@RestController
@RequestMapping("/api/recruitor")
public class RecruitorController {

    @Autowired
    private RecruitorService recruitorService;

    // ✅ Save or Update Recruiter
    @PostMapping("/save")
    public ResponseEntity<Recruiter> saveRecruitor(@RequestBody RecruitorDTO dto) {
        Recruiter saved = recruitorService.createOrUpdateRecruitor(dto);
        return ResponseEntity.ok(saved);
    }

    // ✅ Get Recruiter by Email
    @GetMapping("/{recruitorEmail}")
    public ResponseEntity<?> getRecruitor(@PathVariable String recruitorEmail) {
        try {
            Recruiter recruiter = recruitorService.getRecruitorByEmail(recruitorEmail);
            return ResponseEntity.ok(recruiter);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ex.getMessage()); // Return "Recruiter not found with email: ..."
        }
    }
}

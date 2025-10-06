package com.jobplatform.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.DTO.AuditLogDTO;
import com.jobplatform.Service.AuditLogService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auditLogs")
@RequiredArgsConstructor
public class AuditLogController {

    private final AuditLogService auditLogService;

    // ---------------- CREATE LOG ----------------
    @PostMapping("/create")
    public ResponseEntity<AuditLogDTO> createLog(@RequestBody AuditLogDTO dto) {
        AuditLogDTO savedLog = auditLogService.createLog(dto);
        return ResponseEntity.ok(savedLog);
    }

    // ---------------- GET LOGS BY MODULE ----------------
    @GetMapping("/module/{module}")
    public ResponseEntity<List<AuditLogDTO>> getLogsByModule(@PathVariable String module) {
        List<AuditLogDTO> logs = auditLogService.getLogsByModule(module);
        return logs.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(logs);
    }

    // ---------------- GET LOGS BY ACTOR ----------------
    @GetMapping("/actor/{actor}")
    public ResponseEntity<List<AuditLogDTO>> getLogsByActor(@PathVariable String actor) {
        List<AuditLogDTO> logs = auditLogService.getLogsByActor(actor);
        return logs.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(logs);
    }
}

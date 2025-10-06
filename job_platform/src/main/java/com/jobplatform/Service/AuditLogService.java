package com.jobplatform.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jobplatform.DTO.AuditLogDTO;
import com.jobplatform.Entity.AuditLog;
import com.jobplatform.Repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    // ---------------- CREATE AUDIT LOG ----------------
    public AuditLogDTO createLog(AuditLogDTO dto) {
        AuditLog log = AuditLog.builder()
                .actor(dto.getActor())
                .action(dto.getAction())
                .target(dto.getTarget())
                .module(dto.getModule())
                .timeStamp(LocalDateTime.now())
                .build();

        AuditLog saved = auditLogRepository.save(log);
        return mapToDTO(saved);
    }

    // ---------------- GET LOGS BY MODULE ----------------
    public List<AuditLogDTO> getLogsByModule(String module) {
        return auditLogRepository.findByModule(module)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ---------------- GET LOGS BY ACTOR ----------------
    public List<AuditLogDTO> getLogsByActor(String actor) {
        return auditLogRepository.findByActor(actor)
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ---------------- HELPER METHOD ----------------
    private AuditLogDTO mapToDTO(AuditLog log) {
        return AuditLogDTO.builder()
                .id(log.getId())
                .actor(log.getActor())
                .action(log.getAction())
                .target(log.getTarget())
                .module(log.getModule())
                .timeStamp(log.getTimeStamp())
                .build();
    }
}

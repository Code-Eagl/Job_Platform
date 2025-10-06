package com.jobplatform.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.jobplatform.Entity.Application;
import com.jobplatform.Service.AnalysisService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/analysis")
public class AnalysisController {

    private final AnalysisService analysisService;

    // Utility method to build response
    private ResponseEntity<Map<String, Object>> buildResponse(List<Application> apps, String msg) {
        Map<String, Object> response = new HashMap<>();
        if (apps.isEmpty()) {
            response.put("message", msg);
            response.put("data", null);
        } else {
            response.put("message", "Success");
            response.put("data", apps);
        }
        return ResponseEntity.ok(response);
    }

    // ===== DAILY =====
    @GetMapping("/daily")
    public ResponseEntity<Map<String, Object>> getDailyApplicationsQuery(@RequestParam(required = false) Long jobId) {
        List<Application> apps = analysisService.getDailyApplications(jobId);
        String msg = "No applications found for today" + (jobId != null ? " for job ID " + jobId : "");
        return buildResponse(apps, msg);
    }

    @GetMapping("/daily/job/{jobId}")
    public ResponseEntity<Map<String, Object>> getDailyApplicationsPath(@PathVariable Long jobId) {
        List<Application> apps = analysisService.getDailyApplications(jobId);
        String msg = "No applications found for today for job ID " + jobId;
        return buildResponse(apps, msg);
    }

    // ===== WEEKLY =====
    @GetMapping("/weekly")
    public ResponseEntity<Map<String, Object>> getWeeklyApplicationsQuery(@RequestParam(required = false) Long jobId) {
        List<Application> apps = analysisService.getWeeklyApplications(jobId);
        String msg = "No applications found in the past week" + (jobId != null ? " for job ID " + jobId : "");
        return buildResponse(apps, msg);
    }

    @GetMapping("/weekly/job/{jobId}")
    public ResponseEntity<Map<String, Object>> getWeeklyApplicationsPath(@PathVariable Long jobId) {
        List<Application> apps = analysisService.getWeeklyApplications(jobId);
        String msg = "No applications found in the past week for job ID " + jobId;
        return buildResponse(apps, msg);
    }

    // ===== MONTHLY =====
    @GetMapping("/monthly")
    public ResponseEntity<Map<String, Object>> getMonthlyApplicationsQuery(@RequestParam(required = false) Long jobId) {
        List<Application> apps = analysisService.getMonthlyApplications(jobId);
        String msg = "No applications found in the past month" + (jobId != null ? " for job ID " + jobId : "");
        return buildResponse(apps, msg);
    }

    @GetMapping("/monthly/job/{jobId}")
    public ResponseEntity<Map<String, Object>> getMonthlyApplicationsPath(@PathVariable Long jobId) {
        List<Application> apps = analysisService.getMonthlyApplications(jobId);
        String msg = "No applications found in the past month for job ID " + jobId;
        return buildResponse(apps, msg);
    }
}

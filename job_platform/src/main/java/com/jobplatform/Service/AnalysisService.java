package com.jobplatform.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.jobplatform.Entity.Application;
import com.jobplatform.Repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AnalysisService {

    private final ApplicationRepository applicationRepository;

    // Daily applications
    public List<Application> getDailyApplications(Long jobId) {
        LocalDate today = LocalDate.now();
        return applicationRepository.findAll()
            .stream()
            .filter(app -> (jobId == null || (app.getJob() != null && app.getJob().getId().equals(jobId))))
            .filter(app -> app.getApplicationDate() != null && app.getApplicationDate().isEqual(today))
            .collect(Collectors.toList());
    }

    // Weekly applications
    public List<Application> getWeeklyApplications(Long jobId) {
        LocalDate today = LocalDate.now();
        LocalDate weekStart = today.minusDays(7);
        return applicationRepository.findAll()
            .stream()
            .filter(app -> (jobId == null || (app.getJob() != null && app.getJob().getId().equals(jobId))))
            .filter(app -> app.getApplicationDate() != null 
                           && (app.getApplicationDate().isAfter(weekStart) || app.getApplicationDate().isEqual(weekStart)))
            .collect(Collectors.toList());
    }

    // Monthly applications
    public List<Application> getMonthlyApplications(Long jobId) {
        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.minusDays(30);
        return applicationRepository.findAll()
            .stream()
            .filter(app -> (jobId == null || (app.getJob() != null && app.getJob().getId().equals(jobId))))
            .filter(app -> app.getApplicationDate() != null 
                           && (app.getApplicationDate().isAfter(monthStart) || app.getApplicationDate().isEqual(monthStart)))
            .collect(Collectors.toList());
    }
}

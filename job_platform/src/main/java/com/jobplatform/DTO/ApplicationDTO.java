package com.jobplatform.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationDTO {
    private Long jobId;            // Job the employee wants to apply for
    private String employeeEmail;  // Employee email (logged-in user)
    private String recruiterEmail; // Recruiter email
    private String resumeUrl;      // URL of employee resume
}

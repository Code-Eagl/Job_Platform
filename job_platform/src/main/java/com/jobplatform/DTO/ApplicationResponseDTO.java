package com.jobplatform.DTO;

import com.jobplatform.Enum.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponseDTO {
    private Long applicationId;
    private String employeeName;
    private String jobTitle;
    private ApplicationStatus status;
}

package com.jobplatform.DTO;

import java.time.LocalDate;
import com.jobplatform.Enum.JobType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobPostResponseDTO {
    private Long id;
    private String jobTitle;
    private String companyName;
    private String jobLocation;
    private String jobDescription;
    private String recruiterName;
    private String recruiterEmail;
    private JobType jobType;
    private LocalDate postedDate;
    private LocalDate deadLineDate;
}

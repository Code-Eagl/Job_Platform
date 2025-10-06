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
public class JobPostDTO {
	public Long id;
	public String recruiterEmail;
	public String companyName;
	public String jobTitle;
	public JobType jobType;
	public String jobDescription;
	public String jobLocation;
	public LocalDate postedDate;
	public LocalDate deadLineDate;
	
	
	
	
}

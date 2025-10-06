package com.jobplatform.DTO;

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
public class DashboardDTO {
	public long totalEmployee;
	public long totalRecruiter;
	public long totalJocbs;
	public long totalApplication;
	
	
	
}

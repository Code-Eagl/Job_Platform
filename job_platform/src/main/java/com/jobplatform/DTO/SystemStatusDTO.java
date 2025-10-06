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
public class SystemStatusDTO {
	public int totalUsers;
	public int totalRecruiters;
	public int totalEmployes;
	public int totalAppliations;
	public int totalJobPosts;
	
	
}

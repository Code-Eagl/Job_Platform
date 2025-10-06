package com.jobplatform.DTO;

import com.jobplatform.Enum.PlanName;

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
public class SubscriptionPlanDTO {
	
	public Long id;
	public PlanName planName;  // enum
    // Recruiter limits
	public int maxJob;
	public int maxProfile;
    // Employee limits
	public int maxApplications;
	public int maxJobViews;
	public int validity;  // in days
	public double price;


	
		
}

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
public class RecruitorDTO {
	public Long id;
	public String recruitorName;
	public String recruitorEmail;
	public String companyName;
	public String recruitorPhone;
	public String designation;
	public String userId;
	
	}

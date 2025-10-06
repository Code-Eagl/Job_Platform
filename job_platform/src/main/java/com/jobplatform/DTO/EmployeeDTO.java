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
public class EmployeeDTO {
	public Long id;
	public String name;
	public String email;
	public String phone;
	public String qualification;
	public String collegeName;
	public String passoutYear;
	public String branch;
	public String resumeUrl;
    
	
}

package com.jobplatform.DTO;

import com.jobplatform.Enum.ApplicationStatus;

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
public class UpdateApplicationStatusDTO {
	private Long applicationId;
    public String status;
	
        
}

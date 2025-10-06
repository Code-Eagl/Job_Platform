package com.jobplatform.DTO;

import com.jobplatform.Enum.Role;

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
public class AdminDTO {
	private Long id;
	private String email;
	private Role role;
	private boolean active=true;

	
}

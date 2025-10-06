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
public class RegisterRequest {
	public String firstname;
	public String lastname;
	public String email;
	public String password;
	public Role role;
	
	
}

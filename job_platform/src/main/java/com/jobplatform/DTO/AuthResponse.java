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
public class AuthResponse {
     public String token;
     public Role role;
     public String nessag;
	
}

//features to be added
// logout, recover account,forget pasword

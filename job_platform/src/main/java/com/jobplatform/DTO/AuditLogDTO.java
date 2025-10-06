package com.jobplatform.DTO;

import java.time.LocalDateTime;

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
public class AuditLogDTO {
	private Long id;	
	private String actor;
	private String action;
	private String target;
	private LocalDateTime timeStamp;
	private String module;

	
}

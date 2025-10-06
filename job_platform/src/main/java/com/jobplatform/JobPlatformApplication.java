package com.jobplatform;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackages =  "com.jobplatform.Entity")

public class JobPlatformApplication {

	public static void main(String[] args) {
		System.out.println("yeee the JobPatform is runnng ");
		SpringApplication.run(JobPlatformApplication.class, args);
	}
}

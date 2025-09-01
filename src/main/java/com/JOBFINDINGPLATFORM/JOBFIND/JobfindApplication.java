package com.JOBFINDINGPLATFORM.JOBFIND;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@EntityScan("com.JOBFINDINGPLATFORM.entity")
@SpringBootApplication
public class JobfindApplication {

	public static void main(String[] args) {
		SpringApplication.run(JobfindApplication.class, args);
	}

}

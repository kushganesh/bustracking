package com.college.bustracking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class OnlineBusTrackingSysteApplication {

	public static void main(String[] args) {
		SpringApplication.run(OnlineBusTrackingSysteApplication.class, args);
	}

}

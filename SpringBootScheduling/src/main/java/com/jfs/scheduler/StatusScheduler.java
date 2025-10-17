package com.jfs.scheduler;

import java.time.LocalDateTime;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.stereotype.Component;

@Component
public class StatusScheduler {
		
//	 @Scheduled(fixedRate = 5000)
	 // Run every night at 2 AM
	 //@Scheduled(cron = "0 0 2 * * *")
//	 public void changeStatus() {
//		 System.out.println("Scheduled Method is Executed at "+LocalDateTime.now());
//	 }
}

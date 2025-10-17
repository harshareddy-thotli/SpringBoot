package com.jfs.service;

import java.util.concurrent.ScheduledFuture;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;
import org.springframework.scheduling.support.CronTrigger;
import org.springframework.stereotype.Service;

import com.jfs.dao.AmazonOrdersRepository;
import com.jfs.model.AmazonOrders;
import com.jfs.scheduler.StatusScheduler;

@Service
public class AmazonOrdersService {
	
	@Autowired
	AmazonOrdersRepository ordersRepository;
	
	@Autowired
	ThreadPoolTaskScheduler taskScheduler;
	
	ScheduledFuture<?> scheduledTask;
	
	public AmazonOrders placeOrder(String name) {
		AmazonOrders amazonOrders = new AmazonOrders();
		amazonOrders.setName(name);
		AmazonOrders savedOrder = ordersRepository.save(amazonOrders);
		return savedOrder;
		
	}

	public void startSchedule(String cron) {
		
		if (scheduledTask != null && !scheduledTask.isCancelled()) {
            scheduledTask.cancel(true);
            System.out.println("Job stopped.");
        }
		
		scheduledTask = taskScheduler.schedule(() -> {
            System.out.println("Running dynamic job at: " + java.time.LocalTime.now());
        }, new CronTrigger(cron));
		
	}

}

package com.jfs.controller;

import java.net.URI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.model.AmazonOrders;
import com.jfs.service.AmazonOrdersService;

@RestController
@RequestMapping("/orders")
public class AmazonOrdersController {
	
	@Autowired
	AmazonOrdersService ordersService;
	
	@PostMapping("/placeOrder")
	public ResponseEntity<String> placeOrder(@RequestParam() String name){
		AmazonOrders placedOrder = ordersService.placeOrder(name);
		return ResponseEntity.created(URI.create("/AmazonOrders/" + placedOrder.getOrderId())).build();
	}
	
	@PostMapping("/startSchedule")
	public String startSchedular(@RequestParam String cron) {
		ordersService.startSchedule(cron);
		return "Scheduled";
	}
}

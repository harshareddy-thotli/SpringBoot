package com.jfs.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.jfs.dto.OrderRequestDto;
import com.jfs.dto.OrderResponseDto;

public interface OrderService {

	public OrderResponseDto placeOrder(List<OrderRequestDto> orderRequestDtoList);

	public ResponseEntity<OrderResponseDto> getOrderInfo(long id);

	public ResponseEntity<Void> cancelItem(long orderItemId);
	 

}

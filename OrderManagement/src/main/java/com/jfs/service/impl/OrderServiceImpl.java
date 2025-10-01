package com.jfs.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jfs.dao.OrderItemRepository;
import com.jfs.dao.OrderRepository;
import com.jfs.dao.ProductRepository;
import com.jfs.dto.OrderItemResponseDto;
import com.jfs.dto.OrderRequestDto;
import com.jfs.dto.OrderResponseDto;
import com.jfs.exceptions.OrderItemNotFoundException;
import com.jfs.exceptions.OrderItemNotFoundException;
import com.jfs.exceptions.OrderNotFoundException;
import com.jfs.model.Order;
import com.jfs.model.OrderItem;
import com.jfs.model.Product;
import com.jfs.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
	
	@Autowired
	ProductRepository productRepository;
	
	@Autowired
	OrderRepository orderRepository;
	
	@Autowired
	OrderItemRepository orderItemRepository;
	
	private static final Logger LOGGER =LoggerFactory.getLogger(OrderServiceImpl.class);

	@Override
	public OrderResponseDto placeOrder(List<OrderRequestDto> orderRequestDtoList) {
		
		LOGGER.trace("OrderRequestDto Information : {}",orderRequestDtoList);
		LOGGER.debug("Entered placeOrder method");
		Order order = new Order();
		order.setStatus("Ordered");
		List<OrderItem> orderItems = new ArrayList();
		
		for(OrderRequestDto orderRequestDto:orderRequestDtoList) {
			LOGGER.debug("processing order Request DTO's to order item");
			
			OrderItem orderItem = new OrderItem();
			Product product = productRepository.findById(orderRequestDto.getProductId()).orElseThrow(()->{
				LOGGER.error("cannot find any product with id : {}",orderRequestDto.getProductId());
				return new RuntimeException("Id not found");
			});
			if(product.getStock()>=orderRequestDto.getQuantity()) {
				orderItem.setQuantity(orderRequestDto.getQuantity());
				orderItem.setProduct(product);
				orderItem.setOrder(order);
				orderItems.add(orderItem);
				productRepository.updateStock(product.getProductId(), product.getStock()-orderRequestDto.getQuantity());
			} else {
				LOGGER.warn("Insuffient Quantity only {} available",product.getStock());
			}
			
		}
		
		
		order.setOrderItems(orderItems);
		Order savedOrder = orderRepository.save(order);
		
		return buildOrderResponseDto(savedOrder);
	} 

	private OrderResponseDto buildOrderResponseDto(Order savedOrder) {
		
		LOGGER.debug("Entered buildOrderResponseDto method");
		
		OrderResponseDto orderResponseDto = new OrderResponseDto();
		orderResponseDto.setOrderId(savedOrder.getOrderId());
		orderResponseDto.setStatus(savedOrder.getStatus());
		
		List<OrderItemResponseDto> orderItemResponseDtoList = new ArrayList();
		double totalOrderAmount = 0;
		for(OrderItem orderItem:savedOrder.getOrderItems()) {
			OrderItemResponseDto orderItemResponseDto = new OrderItemResponseDto();
			orderItemResponseDto.setProductId(orderItem.getProduct().getProductId());
			orderItemResponseDto.setProductName(orderItem.getProduct().getProductName());
			orderItemResponseDto.setQuantity(orderItem.getQuantity());
			double productPrice = ((orderItem.getProduct().getPrice())*(100-orderItem.getProduct().getDiscount()) * (orderItem.getQuantity()))/100;
			orderItemResponseDto.setEachProductprice((orderItem.getProduct().getPrice())*(100-orderItem.getProduct().getDiscount())/100);
			orderItemResponseDto.setTotalProductPrice(productPrice);
			totalOrderAmount += productPrice;
			orderItemResponseDtoList.add(orderItemResponseDto);
			
		}
		orderResponseDto.setTotalAmount(totalOrderAmount);
		orderResponseDto.setOrderItems(orderItemResponseDtoList);
		
		LOGGER.debug("return {} from buildOrderResponseDto",orderResponseDto);
		
		return orderResponseDto;
	}

	@Override
	public ResponseEntity<OrderResponseDto> getOrderInfo(long orderId) {
		Order order = orderRepository.findById(orderId).orElseThrow(()-> new OrderNotFoundException("No Order Found with id : "+orderId));
		OrderResponseDto orderResponseDto = buildOrderResponseDto(order);
		return ResponseEntity.status(HttpStatus.OK).body(orderResponseDto);
		
	}

	@Override
	public ResponseEntity<Void> cancelItem(long orderItemId) {
		OrderItem orderItem = orderItemRepository.findById(orderItemId).orElseThrow(()-> new OrderItemNotFoundException("Order Item Not found for Id : "+orderItemId));
		
		orderItemRepository.delete(orderItem);
		long productId = orderItem.getProduct().getProductId();
		int stock = orderItem.getQuantity()+orderItem.getProduct().getStock();
		productRepository.updateStock(productId, stock);
		return ResponseEntity.noContent().build();
	} 

} 

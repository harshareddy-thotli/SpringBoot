package com.jfs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemResponseDto {
	
	private long productId;
	
	private String productName;
	
	private long quantity;
	
	private double eachProductprice;
	
	private double totalProductPrice;
	
}

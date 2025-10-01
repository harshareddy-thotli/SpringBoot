package com.jfs.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductResponseDto {
	
	
	private long productId;
	
	private String productName;
	
	private double price;
	
	private double discount;
	
	private double rating;
	
	private boolean isAvailable;
	
	private int stock;
	
	
}

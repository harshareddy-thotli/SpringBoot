package com.jfs.service;

import java.util.List;

import org.springframework.web.bind.annotation.RequestBody;

import com.jfs.dto.ProductRequestDto;
import com.jfs.dto.ProductResponseDto;

public interface ProductService {
	
	public ProductResponseDto save(ProductRequestDto productRequestDto);
	
	public List<ProductResponseDto> getProducts();
	
	public ProductResponseDto getProductById(long id);
	
	public List<ProductResponseDto> getProductByName(String name);
	
	public List<ProductResponseDto> saveAllProducts(List<ProductRequestDto> productRequestDto);

	public ProductResponseDto updateProductById(long id, double rating);

	public String deleteProductById(long id);
} 

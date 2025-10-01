package com.jfs.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jfs.dto.ProductRequestDto;
import com.jfs.dto.ProductResponseDto;
import com.jfs.service.ProductService;
import com.jfs.service.impl.ProductServiceImpl;

@RestController
@RequestMapping("/products")  //to identify controller uniquely
public class ProductController {
	
	private final ProductService productService;
	
	
	public ProductController(ProductServiceImpl productService) {
		
		this.productService = productService;
		
	}


	@PostMapping("/save") //object mapper converts to json from object after returning
	public ProductResponseDto saveProduct(@RequestBody ProductRequestDto productRequestDto) {
		return productService.save(productRequestDto);
	}
	
	@PostMapping("/save/all")
	public List<ProductResponseDto> saveAllProducts(@RequestBody List<ProductRequestDto> productRequestDto) {
		return productService.saveAllProducts(productRequestDto);
	}
	
	@GetMapping
	public List<ProductResponseDto> getProducts(){
		return productService.getProducts();
	}
	
	@GetMapping("/{id}")
	public ProductResponseDto getProductById(@PathVariable(name = "id")long id) {
		return productService.getProductById(id);
	}
	@GetMapping("/name")
	public List<ProductResponseDto> getProductByName(@RequestParam(name = "productName")String productName) {
		return productService.getProductByName(productName);
	}
	
	@PutMapping("/update/{id}")
	public ProductResponseDto updateProductById(@PathVariable(name="id")long id, @RequestParam(name="rating")double rating) {
		return productService.updateProductById(id,rating);
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteProductById(@PathVariable(name="id")long id) {
		return productService.deleteProductById(id);
	}
	
}

package com.jfs.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.jfs.dao.ProductRepository;
import com.jfs.dao.ProductRepository;
import com.jfs.dto.ProductRequestDto;
import com.jfs.dto.ProductResponseDto;
import com.jfs.model.Product;
import com.jfs.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
	
	private final ProductRepository productRepository;
	
	//spring force it to autowire because of final, and we don't want to put @Autowire in this scenario
	public ProductServiceImpl(ProductRepository productRepository){
		this.productRepository = productRepository;
		
	}

	@Override
	public ProductResponseDto save(ProductRequestDto productRequestDto) {
		
		Product product = new Product();
		product.setProductName(productRequestDto.getProductName());
		product.setPrice(productRequestDto.getPrice());
		product.setDiscount(productRequestDto.getDiscount());
		product.setAvailable(true);
		product.setStock(productRequestDto.getStock());
		
		
		Product savedProduct = productRepository.save(product); 
		ProductResponseDto productResponseDto = new ProductResponseDto();
		
		BeanUtils.copyProperties(savedProduct,productResponseDto );
		
		return productResponseDto;
		
	}

	@Override
	public List<ProductResponseDto> getProducts() {
		
		
		List<Product> products = productRepository.findAll();
		
		return buildProductsResponseList(products);
	}

	private List<ProductResponseDto> buildProductsResponseList(List<Product> products) {
		List<ProductResponseDto> productList = new ArrayList<>();
		for(Product product:products) {
			ProductResponseDto productResponseDto = new ProductResponseDto();
			BeanUtils.copyProperties(product,productResponseDto);
			productList.add(productResponseDto);
		}
		
		return productList;
	} 

	@Override
	public ProductResponseDto getProductById(long id) {
		Product product = productRepository.findById(id).get();
		ProductResponseDto productResponseDto = new ProductResponseDto();
		BeanUtils.copyProperties(product, productResponseDto);
		return productResponseDto;
	}

	@Override
	public List<ProductResponseDto> getProductByName(String name) {
	    List<Product> products = productRepository.findByProductNameContaining(name);
	    return buildProductsResponseList(products); 
	}

	@Override
	public List<ProductResponseDto> saveAllProducts(List<ProductRequestDto> productRequestDto) {
		
		List<Product> products = new ArrayList<>();
		for(ProductRequestDto productDto:productRequestDto) {
			Product productObj = new Product();
			BeanUtils.copyProperties(productDto, productObj);
			productObj.setAvailable(true);
			products.add(productObj);
		}
		List<Product> savedProducts = productRepository.saveAll(products);
		return buildProductsResponseList(products);
	}

	@Override
	public ProductResponseDto updateProductById(long id, double rating) {
		Optional<Product> productOptional = productRepository.findById(id);
		if(productOptional.isPresent()) {
			ProductResponseDto productResponseDto = new ProductResponseDto();
			Product product = productOptional.get();
			product.setRating(rating);
			productRepository.save(product);
			BeanUtils.copyProperties(product, productResponseDto);
			return productResponseDto;
		}
		return new ProductResponseDto();
	}

	@Override
	public String deleteProductById(long id) {
		
		Optional<Product> productOptional = productRepository.findById(id);
		if(productOptional.isPresent()) {
			Product product = productOptional.get();;
			productRepository.delete(product);
			return product.getProductName();
		}
		return "";
	}


}

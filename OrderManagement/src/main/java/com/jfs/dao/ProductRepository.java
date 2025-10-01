package com.jfs.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.jfs.dto.ProductResponseDto;
import com.jfs.model.Product;

import jakarta.transaction.Transactional;

@Repository //optional @EnableJPARepository(comes with @springBootApplication) creates proxy class(dummy class) which is implementing actual interface(we created) and it will give implementation for all the methods---- which is implementing the JpaRepository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
	List<Product> findByProductNameContaining(String name);
	
	@Query("update Product p set p.stock=:stock where p.productId=:productId")
	@Modifying
	@Transactional
	int updateStock(@Param(value="productId")long productId, @Param(value="stock")int stock);
	
}

package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.AmazonOrders;

public interface AmazonOrdersRepository extends JpaRepository<AmazonOrders, Long> {

}

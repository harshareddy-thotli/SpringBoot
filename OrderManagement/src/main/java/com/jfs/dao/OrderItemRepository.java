package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}

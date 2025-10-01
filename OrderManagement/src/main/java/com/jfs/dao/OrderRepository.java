package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}

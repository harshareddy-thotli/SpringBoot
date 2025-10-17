package com.jfs.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jfs.model.Managers;

public interface ManagersRepository extends JpaRepository<Managers, Long> {
	
}

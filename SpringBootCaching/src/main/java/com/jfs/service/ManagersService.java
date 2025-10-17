package com.jfs.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.jfs.dao.ManagersRepository;
import com.jfs.model.Managers;

@Service
public class ManagersService {
	
	@Autowired
	ManagersRepository managersRepository;

	public Managers addManager(String name) {
		Managers mgr = new Managers();
		mgr.setName(name);
		return managersRepository.save(mgr);
		
	}
	
	@Cacheable(value="manager",key="#id")
	public Managers getManager(long id) {
		Managers manager = managersRepository.findById(id).get();
		return manager;
		
	}
	
	@CachePut(value="manager",key="#manager.id")
	public Managers updateName(Managers manager) {
		
		Managers managers = managersRepository.findById(manager.getId()).get();
		managers.setName(manager.getName());
		Managers savedManager = managersRepository.save(managers);
		return savedManager;
	}
	
	@CacheEvict(value="manager",key="#id")
	public void deleteManager(long id) {
		managersRepository.deleteById(id);
		
	}

}

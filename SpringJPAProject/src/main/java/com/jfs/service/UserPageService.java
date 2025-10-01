package com.jfs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.jfs.dao.UserRepository;
import com.jfs.model.User;

@Service
public class UserPageService {
	
	@Autowired
	UserRepository userRepository;
	
	public Page<User> getUserByPageAndSort(int pageNumber,int size) {
		Sort sort = Sort.by("empId").descending();
		PageRequest pageRequest = PageRequest.of(pageNumber, size,sort);
		Page<User> page = userRepository.findAll(pageRequest);
		return page;
		
	}
	
}

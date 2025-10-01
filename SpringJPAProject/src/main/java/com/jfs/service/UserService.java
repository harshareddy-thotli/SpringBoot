package com.jfs.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jfs.dao.UserRepository;
import com.jfs.model.User;

@Service
public class UserService {
	
	@Autowired
	UserRepository userRepository;

	public String save() {
		User user = new User(99,"sams51@gmail.com",11234);
		User savedUser = userRepository.save(user);
		return savedUser.getEmail();
	}
	
	public void getUserByName() {
		User userInfo = userRepository.findByIds(12);
		System.out.println(userInfo);
	}
	
	public void getUserByEmail() {
		User userInfo = userRepository.getByEmail("thirteen@gmail.com");
		System.out.println(userInfo);
	}
	
	public void findByName() {
		User byEmail = userRepository.findByEmail("thirteen@gmail.com");
		System.out.println(byEmail);
	}
	
	public User findByEmailAndSalary(String name,Double salary) {
		User user = userRepository.findByEmailAndSalary(name,salary);
		return user;
	}
	
}

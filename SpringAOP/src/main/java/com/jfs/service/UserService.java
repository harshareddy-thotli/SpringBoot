package com.jfs.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jfs.dao.UserRepository;
import com.jfs.exceptions.UserNotFoundException;
import com.jfs.model.User;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class UserService {
	
	@Autowired
	UserRepository userRepository;
	
	public User save(User user) {
		//log.info("Entered save");
		User savedUser = userRepository.save(user);
		//log.info("Feteched User details : {} ",savedUser);
		//log.info("returning save");
		return savedUser;
	}

	public User getUser(long id) {
		return userRepository.findById(id).orElseThrow(()-> new UserNotFoundException("No User Found"));
	}
}


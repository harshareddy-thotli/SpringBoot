package com.jfs.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.jfs.dao.PersonRepository;
import com.jfs.model.Person;

@Component
public class SecurityUserDetails implements UserDetailsService {
	
	@Autowired
	PersonRepository personRepository;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Person person = personRepository.findByUsername(username);
		return User.builder().username(person.getUsername()).password(person.getPassword()).build();
	}

}

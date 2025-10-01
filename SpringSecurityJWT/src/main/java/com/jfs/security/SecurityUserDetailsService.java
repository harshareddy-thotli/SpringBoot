package com.jfs.security;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.jfs.dao.PersonRepository;
import com.jfs.model.Authority;
import com.jfs.model.Person;

@Component
public class SecurityUserDetailsService implements UserDetailsService {
	
	@Autowired
	PersonRepository personRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Person person = personRepository.findByEmail(username);
		List<GrantedAuthority> authorities = new ArrayList();
		
		List<Authority> authoritiesFromDB = person.getAuthorities();
		for(Authority authority:authoritiesFromDB) {
			authorities.add(new SimpleGrantedAuthority(authority.getRole()));
		}
		
		return User.builder().username(person.getEmail()).password(person.getPassword()).
				authorities(authorities).build();
		
	}
}

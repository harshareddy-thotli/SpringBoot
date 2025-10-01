package com.jfs.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
	
//	@Bean
//	public UserDetailsService userDetailsService() {
//		UserDetails user1 = User.builder()
//								.username("hari")
//								.password(passwordEncoder().encode("secret"))
//								.build();
//		UserDetails user2 = User.builder()
//								.username("suresh")
//								.password(passwordEncoder().encode("secret"))
//								.build();
//		
//		return new InMemoryUserDetailsManager(user1,user2);
//	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	@Bean
	public SecurityFilterChain defaultSecurityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(authorize -> authorize.
												requestMatchers("/login")
												.authenticated()
												.requestMatchers("/signup")
												.permitAll()
												.requestMatchers("/noaccess")
												.denyAll())
										.formLogin(Customizer.withDefaults())
										.httpBasic(Customizer.withDefaults());
		return http.build();
	}
	
}

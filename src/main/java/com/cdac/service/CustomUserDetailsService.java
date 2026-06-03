package com.cdac.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import com.cdac.model.Users;
import com.cdac.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
	
	@Autowired
	private UserRepository repo;
	
	public UserDetails loadUserByUsername(String userName) {
		
	 	Users myUser = repo.findByUsername(userName).orElseThrow();
	 	
	 	return User.builder()
	 			.username(myUser.getUsername())
	 			.password(myUser.getPassword())
	 			.roles(myUser.getRole())
	 			.build();
		
	}

}

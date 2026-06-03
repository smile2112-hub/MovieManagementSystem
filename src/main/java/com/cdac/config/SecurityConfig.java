package com.cdac.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {
	
	//@Bean
	public UserDetailsService userDetailsService() {
//		UserDetails roshith = User.withUsername("roshith")
//		.password("$2a$12$jqwbFxYibYULKQ1sb8KPceMVMjc88ugO2BrkMyhUcVCBEEEH/ocim")
//		.roles("USER")
//		.build();
		
		UserDetails sravan = User.withUsername("sravan")
				//.password("{noop}sravan123")
				.password("$2a$12$HP7b6v/bKNjTQimoJsDDPeWeg2LRh2XkW3bJmGn7I1us5dlta5RGy")
				.roles("USER")
				.build();
		
		return new InMemoryUserDetailsManager(roshith,sravan);

	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

}

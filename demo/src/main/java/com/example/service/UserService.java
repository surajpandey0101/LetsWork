package com.example.service;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import com.example.entity.User;

public interface UserService {
	void saveUser(User user);

	User findByUserName(String user);

	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;
}

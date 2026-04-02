package com.example.serviceImple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.example.entity.User;
import com.example.repository.UserRepo;
import com.example.service.UserService;

@Service
public class UserServiceImpl implements UserService {
	@Autowired
	private UserRepo repo;

	@Override
	public void saveUser(User user) {
		repo.save(user);
	}

	@Override
	public User findByUserName(String user) {
		User byUserName = repo.findByUserName(user);
		return byUserName;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

		User user = repo.findByUserName(username);

		if (user == null) {
			throw new UsernameNotFoundException("User not found");
		}

		return org.springframework.security.core.userdetails.User.withUsername(user.getUserName())
				.password("{noop}" + user.getPassword()).roles(user.getRole()).build();
	}
}

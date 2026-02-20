package com.manager.Task.services;

import com.manager.Task.dtos.LoginDto;
import com.manager.Task.dtos.RegisterUserDto;
import com.manager.Task.dtos.UserDto;
import com.manager.Task.entities.User;
import com.manager.Task.mappers.UserMapper;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Objects;


@Service
@AllArgsConstructor

public class AuthService {
	private UserRepository userRepository;
	private UserMapper userMapper;
	private PasswordEncoder passwordEncoder;
	private AuthenticationManager authenticationManager;

	public UserDto createUser(RegisterUserDto registerRequest) {
		if(userRepository.existsByEmail(registerRequest.getEmail())) {
			throw new RuntimeException("The email already exists");
		}

		if(userRepository.existsByUsername(registerRequest.getUsername())) {
			throw new RuntimeException("The user already exists");
		}

		User user = userMapper.toEntity(registerRequest);
		user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
		userRepository.save(user);

		return userMapper.toDto(user);
	}

	public User login(LoginDto loginRequest) {

		User user = userRepository.findByUsername(loginRequest.getUsername())
				.orElseThrow(() -> new RuntimeException("User not found"));

		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(
						loginRequest.getUsername(),
						loginRequest.getPassword()
				)
		);

		return user;
	}

	public UserDto loggedInUser() {
		var authentication = SecurityContextHolder.getContext().getAuthentication();
		assert authentication != null;
		Long userId = (Long) authentication.getPrincipal();
		assert userId != null;
		User user = userRepository.findById(userId).orElse(null);

		if(user == null)
			throw new RuntimeException("User not found");

		return userMapper.toDto(user);
	}

	public boolean isAuthenticated(Long userIdFromRequest) {
		var authentication = SecurityContextHolder.getContext().getAuthentication();
		Long userId = (Long) authentication.getPrincipal();

		return Objects.equals(userId, userIdFromRequest);
	}
}


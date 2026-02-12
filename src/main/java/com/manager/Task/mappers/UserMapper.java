package com.manager.Task.mappers;

import com.manager.Task.dtos.RegisterUserDto;
import com.manager.Task.dtos.UserDto;
import com.manager.Task.entities.User;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class UserMapper {

	public User toEntity(RegisterUserDto dto) {
		return User.builder()
				.username(dto.getUsername())
				.email(dto.getEmail())
				.password(dto.getPassword())
				.createdAt(LocalDateTime.now())
				.build();
	}

	public UserDto toDto(User user) {
		return UserDto.builder()
				.id(user.getId())
				.email(user.getEmail())
				.username(user.getUsername())
				.build();
	}
}

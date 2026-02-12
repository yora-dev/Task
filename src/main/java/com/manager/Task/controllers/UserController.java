package com.manager.Task.controllers;

import com.manager.Task.dtos.ApiResponse;
import com.manager.Task.dtos.UserDto;
import com.manager.Task.services.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {
	private AuthService authService;

	@GetMapping("/me")
	public ResponseEntity<ApiResponse<UserDto>> loggedInUser() {
		return ResponseEntity.ok(new ApiResponse<>(
				true,
				null,
				authService.loggedInUser()));
	}
}

package com.manager.Task.dtos;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginDto {
	@NotNull(message = "Username is required.")
	private String username;

	@NotNull
	@Size(min = 6, max = 25, message = "Password has to be between 6 and 25 characters.")
	private String password;
}

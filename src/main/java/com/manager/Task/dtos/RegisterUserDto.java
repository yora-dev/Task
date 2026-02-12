package com.manager.Task.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterUserDto {
	@NotNull(message = "Username is Required")
	private String username;

	@NotNull(message = "Email is required")
	@Email(message = "Enter a valid email")
	private String email;

	@NotNull
	@Size(min = 6, max = 25, message = "Password has to be between 6 and 25 characters")
	private String password;
}

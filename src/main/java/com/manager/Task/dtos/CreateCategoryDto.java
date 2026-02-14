package com.manager.Task.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CreateCategoryDto {
	@NotNull(message = "Name is required")
	private String name;

	@NotNull
	private Long userId;
}

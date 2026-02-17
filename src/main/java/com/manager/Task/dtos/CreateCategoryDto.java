package com.manager.Task.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@AllArgsConstructor
@Getter
@Setter
@Builder
public class CreateCategoryDto {
	private String name;

	@NotNull
	private Long userId;
}

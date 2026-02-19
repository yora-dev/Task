package com.manager.Task.dtos;

import com.manager.Task.entities.Task;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class CategoryDto {
	private Long id;
	private String name;
	private Long userId;
	private LocalDateTime createdAt;
	private List<TaskDto> tasks;
}

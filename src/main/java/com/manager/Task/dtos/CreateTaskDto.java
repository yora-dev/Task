package com.manager.Task.dtos;

import com.manager.Task.entities.TaskPriority;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreateTaskDto {
	private String title;
	private String description;
	private TaskPriority priority;
	private LocalDateTime dueDate;
	private Long userId;
	private String categoryName;
}



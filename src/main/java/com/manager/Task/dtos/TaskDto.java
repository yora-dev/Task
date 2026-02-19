package com.manager.Task.dtos;

import com.manager.Task.entities.TaskPriority;
import com.manager.Task.entities.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class TaskDto {
	private Long id;
	private String title;
	private String description;
	private TaskStatus status;
	private TaskPriority priority;
	private LocalDateTime dueDate;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private Long userId;
	private Long categoryId;
}

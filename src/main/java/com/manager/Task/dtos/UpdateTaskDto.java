package com.manager.Task.dtos;

import com.manager.Task.entities.TaskPriority;
import com.manager.Task.entities.TaskStatus;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class UpdateTaskDto {
	private String title;
	private String description;
	private TaskPriority priority;
	private TaskStatus status;
	private LocalDateTime dueDate;
}

//{
//		"title": "Updated Task Title",
//		"description": "Updated Task Description",
//		"priority": "HIGH",
//		"status": "IN_PROGRESS",
//		"dueDate": "2024-07-01T12:00:00"
//}
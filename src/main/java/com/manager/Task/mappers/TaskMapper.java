package com.manager.Task.mappers;

import com.manager.Task.dtos.CreateTaskDto;
import com.manager.Task.dtos.TaskDto;
import com.manager.Task.entities.Task;
import com.manager.Task.entities.TaskPriority;
import com.manager.Task.entities.TaskStatus;
import com.manager.Task.repositories.CategoryRepository;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@AllArgsConstructor
public class TaskMapper {

	private UserRepository userRepository;
	private CategoryRepository categoryRepository;

	public Task toEntity(CreateTaskDto dto) {
		return Task.builder()
				.title(dto.getTitle())
				.description(dto.getDescription())
				.status(TaskStatus.TODO)
				.priority(TaskPriority.MEDIUM)
				.dueDate(dto.getDueDate())
				.createdAt(LocalDateTime.now())
				.user(userRepository.findById(dto.getUserId()).orElseThrow())
				.category(categoryRepository.findByNameAndUserId(dto.getCategoryName(), dto.getUserId()).orElseThrow())
				.build();
	}

	public TaskDto toDto(Task task) {
		return TaskDto.builder()
				.id(task.getId())
				.title(task.getTitle())
				.description(task.getDescription())
				.status(task.getStatus())
				.priority(task.getPriority())
				.dueDate(task.getDueDate())
				.createdAt(task.getCreatedAt())
				.updatedAt(task.getUpdatedAt())
				.userId(task.getUser().getId())
				.categoryId(task.getCategory().getId())
				.build();
	}
}

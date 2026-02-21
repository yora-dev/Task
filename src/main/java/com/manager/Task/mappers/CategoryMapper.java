package com.manager.Task.mappers;

import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.TaskDto;
import com.manager.Task.entities.Category;
import com.manager.Task.entities.Task;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Component
public class CategoryMapper {
	private UserRepository userRepository;
	private TaskMapper taskMapper;

	public Category toEntity(CreateCategoryDto dto) {
		return Category
				.builder()
				.name(dto.getName())
				.createdAt(LocalDateTime.now())
				.user(userRepository.findById(dto.getUserId()).orElseThrow())
				.build();
	}

	public CategoryDto toDto(Category category) {
		List<TaskDto> tasks;
		if(category.getTasks() == null) {
			 tasks = new ArrayList<>();
		}
		else {
			 tasks = category.getTasks().stream().map(taskMapper::toDto).toList();
		}

		return CategoryDto
				.builder()
				.id(category.getId())
				.userId(category.getUser().getId())
				.name(category.getName())
				.createdAt(category.getCreatedAt())
				.tasks(tasks)
				.build();
	}

}

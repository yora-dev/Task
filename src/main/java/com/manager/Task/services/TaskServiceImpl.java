package com.manager.Task.services;

import com.manager.Task.dtos.CreateTaskDto;
import com.manager.Task.dtos.TaskDto;
import com.manager.Task.entities.Category;
import com.manager.Task.entities.Task;
import com.manager.Task.entities.User;
import com.manager.Task.mappers.TaskMapper;
import com.manager.Task.repositories.CategoryRepository;
import com.manager.Task.repositories.TaskRepository;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {

	private TaskRepository taskRepository;
	private UserRepository userRepository;
	private CategoryRepository categoryRepository;
	private TaskMapper taskMapper;

	@Override
	public TaskDto createTask(CreateTaskDto dto) {
		User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found."));

		if (!categoryRepository.existsByNameAndUserId(dto.getCategoryName(), dto.getUserId())) {
			Category category = new Category();
			category.setName(dto.getCategoryName());
			category.setCreatedAt(LocalDateTime.now());
			category.setUser(userRepository.findById(dto.getUserId()).get());
			categoryRepository.save(category);
		}

		Category categoryA = categoryRepository.findByNameAndUserId(dto.getCategoryName(), dto.getUserId()).orElseThrow();

		Task task = taskMapper.toEntity(dto);
		taskRepository.save(task);

		return taskMapper.toDto(task);
	}

	@Override
	public List<TaskDto> getCategoryTasks(Long categoryId, Long userId) {
		var tasks = taskRepository.findByCategoryIdAndUserId(categoryId, userId);
		return tasks.stream().map(taskMapper::toDto).toList();
	}

	@Override
	public List<TaskDto> getUserTasks(Long userId) {

		var tasks = taskRepository.findByUserId(userId);
		return tasks.stream().map(taskMapper::toDto).toList();
	}

	@Override
	public TaskDto getTask(Long taskId) {
		Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found."));

		return taskMapper.toDto(task);
	}
}

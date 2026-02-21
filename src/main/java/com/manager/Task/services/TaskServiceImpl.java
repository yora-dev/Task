package com.manager.Task.services;

import com.manager.Task.dtos.CreateTaskDto;
import com.manager.Task.dtos.TaskDto;
import com.manager.Task.dtos.UpdateTaskDto;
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
import java.util.Objects;

@Service
@AllArgsConstructor
public class TaskServiceImpl implements TaskService {

	private TaskRepository taskRepository;
	private UserRepository userRepository;
	private CategoryRepository categoryRepository;
	private TaskMapper taskMapper;

	@Override
	public TaskDto createTask(Long userId, CreateTaskDto dto) {
		User user = userRepository.findById(dto.getUserId()).orElseThrow(() -> new RuntimeException("User not found."));

		if (!categoryRepository.existsByNameAndUserId(dto.getCategoryName(), dto.getUserId())) {
			Category category = new Category();

			if(dto.getCategoryName() == null || dto.getCategoryName().isEmpty()) {
				category.setName("Uncategorized");
			} else {
				category.setName(dto.getCategoryName());
			}

			category.setCreatedAt(LocalDateTime.now());
			category.setUser(userRepository.findById(dto.getUserId()).get());
			categoryRepository.save(category);
		}

		Category category = categoryRepository.findByNameAndUserId(dto.getCategoryName(), dto.getUserId()).orElseThrow();
		category.setUpdatedAt(LocalDateTime.now());

		Task task = taskMapper.toEntity(dto);
		task.setUser(userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found.")));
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
	public TaskDto getTask(Long userId, Long taskId) {
		Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found."));
		isAuthenticated(userId, task);

		return taskMapper.toDto(task);
	}

	@Override
	public TaskDto updateTask(Long userId, Long taskId, UpdateTaskDto dto) {

		Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found."));

		isAuthenticated(userId, task);
		
		if(dto.getTitle() != null || dto.getTitle().isBlank()) {
			task.setTitle(dto.getTitle());
		}

		if(dto.getDescription() != null || dto.getDescription().isBlank()) {
			task.setDescription(dto.getDescription());
		}

		if(dto.getStatus() != null) {
			task.setStatus(dto.getStatus());
		}

		if(dto.getPriority() != null) {
			task.setPriority(dto.getPriority());
		}

		if(dto.getDueDate() != null) {
			task.setDueDate(dto.getDueDate());
		}

		task.setUpdatedAt(LocalDateTime.now());
		taskRepository.save(task);

		return taskMapper.toDto(task);
	}

	@Override
	public void deleteTask(Long userId, Long taskId) {
		Task task = taskRepository.findById(taskId).orElseThrow(() -> new RuntimeException("Task not found."));

		isAuthenticated(userId, task);

		taskRepository.delete(task);
	}

	private static void isAuthenticated(Long userId, Task task) {
		if (!Objects.equals(task.getUser().getId(), userId)) {
			throw new RuntimeException("Unauthorized");
		}
	}
}

package com.manager.Task.services;

import com.manager.Task.dtos.CreateTaskDto;
import com.manager.Task.dtos.TaskDto;
import com.manager.Task.dtos.UpdateTaskDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface TaskService {
	TaskDto createTask(CreateTaskDto dto);
	List<TaskDto> getCategoryTasks(Long userId, Long categoryId);
	List<TaskDto> getUserTasks(Long userId);
	TaskDto getTask(Long taskId);
	TaskDto updateTask(Long taskId, UpdateTaskDto dto);
}

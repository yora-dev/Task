package com.manager.Task.services;

import com.manager.Task.dtos.CreateTaskDto;
import com.manager.Task.dtos.TaskDto;
import org.springframework.stereotype.Service;

@Service
public interface TaskService {
	TaskDto createTask(CreateTaskDto dto);


}

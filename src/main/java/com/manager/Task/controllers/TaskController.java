package com.manager.Task.controllers;

import com.manager.Task.dtos.*;
import com.manager.Task.services.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/tasks")
@AllArgsConstructor
@Controller
@RestController
public class TaskController {
	private TaskService taskService;

	@PostMapping
	public ResponseEntity<ApiResponse<TaskDto>> createTask(@RequestBody CreateTaskDto dto) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.createTask(dto)
		);

		return new ResponseEntity<>(response ,HttpStatus.CREATED);
	}
}

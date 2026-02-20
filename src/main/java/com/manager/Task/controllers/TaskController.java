package com.manager.Task.controllers;

import com.manager.Task.dtos.*;
import com.manager.Task.services.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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

	@GetMapping
	public ResponseEntity<ApiResponse<List<TaskDto>>> getCategoryTasks(@RequestParam Long categoryId, @RequestParam Long userId) {
		ApiResponse<List<TaskDto>> response = new ApiResponse<>(
				true,
				null,
				taskService.getCategoryTasks(categoryId, userId));
		return ResponseEntity.ok(response);
 	}

	 @GetMapping("/user")
	 public ResponseEntity<ApiResponse<List<TaskDto>>> getUserTasks(@RequestParam Long userId) {
		ApiResponse<List<TaskDto>> response = new ApiResponse<>(
				true,
				null,
				taskService.getUserTasks(userId));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{taskId}")
	public ResponseEntity<ApiResponse<TaskDto>> getTask(@PathVariable Long taskId) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.getTask(taskId)
		);

		return ResponseEntity.ok(response);
	}

	@PatchMapping("/update/{taskId}")
	public ResponseEntity<ApiResponse<TaskDto>> updateTask(@PathVariable Long taskId, @RequestBody UpdateTaskDto dto) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.updateTask(taskId, dto)
		);

		return ResponseEntity.ok(response);
	}
}

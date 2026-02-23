package com.manager.Task.controllers;

import com.manager.Task.dtos.*;
import com.manager.Task.services.TaskService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

@RequestMapping("/tasks")
@AllArgsConstructor
@Controller
@RestController
public class TaskController {
	private TaskService taskService;

	@PostMapping
	public ResponseEntity<ApiResponse<TaskDto>> createTask(@AuthenticationPrincipal Long userId, @RequestBody CreateTaskDto dto) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.createTask(userId, dto)
		);

		return new ResponseEntity<>(response ,HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<TaskDto>>> getCategoryTasks(@RequestParam Long categoryId, @AuthenticationPrincipal Long userId) {
		ApiResponse<List<TaskDto>> response = new ApiResponse<>(
				true,
				null,
				taskService.getCategoryTasks(categoryId, userId));
		return ResponseEntity.ok(response);
 	}

	 @GetMapping("/user")
	 public ResponseEntity<ApiResponse<List<TaskDto>>> getUserTasks(@RequestParam Long userId, @AuthenticationPrincipal Long userIdFromToken) {
		if(!Objects.equals(userIdFromToken, userId)) {
			return new ResponseEntity<>(new ApiResponse<>(false, Collections.singletonList("Unauthorize"), null), HttpStatus.FORBIDDEN);
		}
		ApiResponse<List<TaskDto>> response = new ApiResponse<>(
				true,
				null,
				taskService.getUserTasks(userId));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{taskId}")
	public ResponseEntity<ApiResponse<TaskDto>> getTask(@AuthenticationPrincipal Long userId, @PathVariable Long taskId) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.getTask(userId, taskId)
		);

		return ResponseEntity.ok(response);
	}

	@PatchMapping("/update/{taskId}")
	public ResponseEntity<ApiResponse<TaskDto>> updateTask(@AuthenticationPrincipal Long userId,  @PathVariable Long taskId, @RequestBody UpdateTaskDto dto) {
		ApiResponse<TaskDto> response = new ApiResponse<>(
				true,
				null,
				taskService.updateTask(userId, taskId, dto)
		);

		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/{taskId}")
	public ResponseEntity<Void> deleteTask(@AuthenticationPrincipal Long userId, @PathVariable Long taskId) {
		taskService.deleteTask(userId, taskId);
		return ResponseEntity.noContent().build();
	}
}

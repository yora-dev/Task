package com.manager.Task.controllers;

import com.manager.Task.dtos.ApiResponse;
import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
import com.manager.Task.entities.User;
import com.manager.Task.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/category")
@Controller
public class CategoryController {
	private CategoryService categoryService;

	@PostMapping
	public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@AuthenticationPrincipal User user, @RequestBody CreateCategoryDto dto) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.createCategory(user.getId(), dto));
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<CategoryDto>>> getUserCategory(@AuthenticationPrincipal User user) {
		ApiResponse<List<CategoryDto>> response = new ApiResponse<>(
				true,
				null,
				categoryService.getUserCategories(user.getId()));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{categoryId}")
	public ResponseEntity<ApiResponse<CategoryDto>> getCategoryById(@AuthenticationPrincipal User user, @PathVariable Long categoryId) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.getCategoryById(user.getId(), categoryId));
		return ResponseEntity.ok(response);
	}

	@PatchMapping("/update/{categoryId}")
	public ResponseEntity<ApiResponse<CategoryDto>> update(
			@AuthenticationPrincipal User user,
			@PathVariable Long categoryId,
			@RequestBody UpdateCategoryDto dto
	) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.updateCategory(user.getId(), categoryId, dto));
		return ResponseEntity.ok(response);
	}
}

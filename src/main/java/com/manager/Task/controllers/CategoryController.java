package com.manager.Task.controllers;

import com.manager.Task.dtos.ApiResponse;
import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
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
	public ResponseEntity<ApiResponse<CategoryDto>> createCategory(@AuthenticationPrincipal Long userId, @RequestBody CreateCategoryDto dto) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.createCategory(userId, dto));
		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<ApiResponse<List<CategoryDto>>> getUserCategory(@AuthenticationPrincipal Long userId) {
		ApiResponse<List<CategoryDto>> response = new ApiResponse<>(
				true,
				null,
				categoryService.getUserCategories(userId));
		return ResponseEntity.ok(response);
	}

	@GetMapping("/{categoryId}")
	public ResponseEntity<ApiResponse<CategoryDto>> getCategoryById(@AuthenticationPrincipal Long userId, @PathVariable Long categoryId) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.getCategoryById(userId, categoryId));
		return ResponseEntity.ok(response);
	}

	@PatchMapping("/update/{categoryId}")
	public ResponseEntity<ApiResponse<CategoryDto>> update(
			@AuthenticationPrincipal Long userId,
			@PathVariable Long categoryId,
			@RequestBody UpdateCategoryDto dto
	) {
		ApiResponse<CategoryDto> response = new ApiResponse<>(
				true,
				null,
				categoryService.updateCategory(userId, categoryId, dto));
		return ResponseEntity.ok(response);
	}

	@DeleteMapping("/deleteWithTasks/{categoryId}")
	public ResponseEntity<Void> deleteWithTasks(@AuthenticationPrincipal Long userId, @PathVariable Long categoryId) {
		categoryService.deleteCategoryWithTasks(userId, categoryId);
		return ResponseEntity.noContent().build();
	}

	@DeleteMapping("/deleteWithOutTasks/{categoryId}")
	public ResponseEntity<Void> deleteWithOutTasks(@AuthenticationPrincipal Long userId, @PathVariable Long categoryId) {
		categoryService.deleteCategoryWithOutTasks(userId, categoryId);
		return ResponseEntity.noContent().build();
	}

}

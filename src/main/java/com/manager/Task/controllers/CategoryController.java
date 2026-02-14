package com.manager.Task.controllers;

import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
import com.manager.Task.services.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/category")
public class CategoryController {
	private CategoryService categoryService;

	@PostMapping("/create")
	public ResponseEntity<CategoryDto> createCategory(@RequestBody CreateCategoryDto dto) {
		return new ResponseEntity<>(categoryService.createCategory(dto), HttpStatus.CREATED);
	}

	@GetMapping
	public ResponseEntity<List<CategoryDto>> getUserCategory(@RequestParam Long userId) {
		return ResponseEntity.ok(categoryService.getUserCategories(userId));
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoryDto> getCategoryById(@PathVariable Long categoryId) {
		return ResponseEntity.ok(categoryService.getCategoryById(categoryId));
	}

	@PutMapping("/update")
	public ResponseEntity<CategoryDto> update(
			@RequestParam Long userId,
			@RequestParam Long categoryId,
			@RequestBody UpdateCategoryDto dto) {
		return ResponseEntity.ok(categoryService.updateCategory(userId, categoryId, dto));
	}
}

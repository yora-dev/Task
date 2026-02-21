package com.manager.Task.services;

import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CategoryService {
	CategoryDto createCategory(Long userId, CreateCategoryDto request);

	List<CategoryDto> getUserCategories(Long userId);

	CategoryDto getCategoryById(Long userId, Long categoryId);

	CategoryDto updateCategory(Long userId, Long categoryId, UpdateCategoryDto dto);

	void deleteCategoryWithTasks(Long userId, Long categoryId);
	void deleteCategoryWithOutTasks(Long userId, Long categoryId);

}

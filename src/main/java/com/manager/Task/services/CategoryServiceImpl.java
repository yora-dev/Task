package com.manager.Task.services;

import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
import com.manager.Task.entities.Category;
import com.manager.Task.entities.User;
import com.manager.Task.mappers.CategoryMapper;
import com.manager.Task.repositories.CategoryRepository;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
	private UserRepository userRepository;
	private CategoryMapper categoryMapper;
	private CategoryRepository categoryRepository;

	@Override
	public CategoryDto createCategory(CreateCategoryDto request) {
		User user = userRepository.findById(request.getUserId()).orElseThrow(
				() -> new RuntimeException("User not found"));

		if(categoryRepository.existsByUserIdCategoryName(request.getName(), request.getUserId())) {
			Category category = categoryRepository.findByNameAndUserId(request.getName(), request.getUserId());
			return categoryMapper.toDto(category);
		}

		Category category = categoryMapper.toEntity(request);
		categoryRepository.save(category);

		return categoryMapper.toDto(category);
	}

	@Override
	public List<CategoryDto> getUserCategories(Long userId) {
		User user = userRepository.findById(userId).orElseThrow(
				() -> new RuntimeException("User not found"));

		List<Category> categories = categoryRepository.findAllByUserId(userId);

		return categories
				.stream()
				.map(categoryMapper::toDto)
				.toList();
	}

	@Override
	public CategoryDto getCategoryById(Long categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(
				() -> new RuntimeException("Category not found."));

		return categoryMapper.toDto(category);
	}

	@Override
	public CategoryDto updateCategory(Long userId, Long categoryId, UpdateCategoryDto dto) {
		User user = userRepository.findById(userId).orElseThrow(
				() -> new RuntimeException("User not found."));

		Category category = categoryRepository.findByIdAndUserId(categoryId, userId).orElseThrow(
				() -> new RuntimeException("Category not found for this user."));

		category.setName(dto.getName());
		category.setUpdatedAt(LocalDateTime.now());
		categoryRepository.save(category);

		return categoryMapper.toDto(category);
	}
}

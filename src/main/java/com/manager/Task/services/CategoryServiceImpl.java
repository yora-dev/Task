package com.manager.Task.services;

import com.manager.Task.dtos.CategoryDto;
import com.manager.Task.dtos.CreateCategoryDto;
import com.manager.Task.dtos.UpdateCategoryDto;
import com.manager.Task.entities.Category;
import com.manager.Task.entities.Task;
import com.manager.Task.entities.User;
import com.manager.Task.mappers.CategoryMapper;
import com.manager.Task.repositories.CategoryRepository;
import com.manager.Task.repositories.TaskRepository;
import com.manager.Task.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class CategoryServiceImpl implements CategoryService {
	private UserRepository userRepository;
	private CategoryMapper categoryMapper;
	private CategoryRepository categoryRepository;
	private TaskRepository taskRepository;

	@Override
	public CategoryDto createCategory(Long userId, CreateCategoryDto request) {
		User user = userRepository.findById(request.getUserId()).orElseThrow(
				() -> new RuntimeException("User not found"));

		if(!Objects.equals(request.getUserId(), userId)) {
			throw new RuntimeException("Unauthorized");
		}

		if(categoryRepository.existsByNameAndUserId(request.getName(), request.getUserId())) {
			Category category = categoryRepository.findByNameAndUserId(request.getName(), request.getUserId()).get();
			return categoryMapper.toDto(category);
		}

		Category category = categoryMapper.toEntity(request);
		if(category.getName() == null || category.getName().isEmpty()) {
			category.setName("Uncategorized");
		}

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
	public CategoryDto getCategoryById(Long userId, Long categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(
				() -> new RuntimeException("Category not found."));
		if(!Objects.equals(userId, category.getUser().getId())) {
			throw new RuntimeException("Unauthorized");
		}
		return categoryMapper.toDto(category);
	}

	@Override
	public CategoryDto updateCategory(Long userId, Long categoryId, UpdateCategoryDto dto) {
		User user = userRepository.findById(userId).orElseThrow(
				() -> new RuntimeException("User not found."));

		Category category = categoryRepository.findByIdAndUserId(categoryId, userId).orElseThrow(
				() -> new RuntimeException("Category not found for this user."));
		if(dto.getName() == null) {
			category.setName("Uncategorized");
		} else {
			category.setName(dto.getName());
		}

		category.setUpdatedAt(LocalDateTime.now());
		categoryRepository.save(category);

		return categoryMapper.toDto(category);
	}

	@Override
	public void deleteCategoryWithTasks(Long userId, Long categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(
				() -> new RuntimeException("Category not found for this user."));

		if(!Objects.equals(category.getUser().getId(), userId)) {
			throw new RuntimeException("Unauthorized");
		}


		categoryRepository.delete(category);
	}

	@Override
	public void deleteCategoryWithOutTasks(Long userId, Long categoryId) {
		Category category = categoryRepository.findById(categoryId).orElseThrow(
				() -> new RuntimeException("Category not found for this user."));

		if(Objects.equals(category.getName(), "Uncategorized")) {
			throw new RuntimeException("Cannot delete Uncategorized category.");
		}

		if(!Objects.equals(category.getUser().getId(), userId)) {
			throw new RuntimeException("Unauthorized");
		}

		List<Task> tasks = taskRepository.findByCategoryId(categoryId);
		Category uncategorized = categoryRepository.findByName("Uncategorized")
				.orElseGet(() -> {
					Category newCategory = new Category();
					newCategory.setName("Uncategorized");
					newCategory.setUser(category.getUser());
					newCategory.setCreatedAt(LocalDateTime.now());
					categoryRepository.save(newCategory);
					return newCategory;
				});

		for(Task task : tasks) {
			task.setCategory(uncategorized);
			taskRepository.save(task);
		}

		categoryRepository.save(uncategorized);

		categoryRepository.delete(category);

	}
}

package com.manager.Task.repositories;

import com.manager.Task.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	boolean existsByUserIdCategoryName(String name, Long userId);
	Category findByNameAndUserId(String name, Long userId);
	Optional<Category> findByIdAndUserId (Long categoryId, Long userId);

	List<Category> findAllByUserId(Long userId);
}

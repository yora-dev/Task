package com.manager.Task.repositories;

import com.manager.Task.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository

public interface CategoryRepository extends JpaRepository<Category, Long> {
	boolean existsByNameAndUserId(String name, Long userId);
	Optional<Category> findByNameAndUserId(String name, Long userId);
	Optional<Category> findByIdAndUserId (Long categoryId, Long userId);
	List<Category> findAllByUserId(Long userId);

	Optional<Category> findByName(String name);
}

package com.manager.Task.repositories;

import com.manager.Task.entities.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
	List<Task> findByCategoryIdAndUserId(Long categoryId, Long userId);
	List<Task> findByUserId(Long userId);

	Optional<Task> findById(Long taskId);

	List<Task> findByCategoryId(Long categoryId);
}

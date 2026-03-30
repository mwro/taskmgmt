package com.example.taskmgmt.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.history.RevisionRepository;

import com.example.taskmgmt.model.Task;
import com.example.taskmgmt.model.TaskStatus;

public interface TaskRepository extends JpaRepository<Task, UUID> ,
		RevisionRepository<Task, UUID, Integer> {

	Page<Task> findByStatusNot(TaskStatus status, Pageable pageable);

	Optional<Task> findByIdAndStatusNot(UUID id, TaskStatus status);


//
//	Page<Task> findRevisions(String id, Pageable pageable);
}

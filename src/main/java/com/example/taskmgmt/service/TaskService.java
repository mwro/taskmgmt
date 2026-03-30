package com.example.taskmgmt.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.history.Revision;
import org.springframework.stereotype.Service;

import com.example.taskmgmt.model.Task;
import com.example.taskmgmt.model.TaskStatus;
import com.example.taskmgmt.repository.TaskRepository;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TaskService {

	private final TaskRepository taskRepository;

	public Task saveTask(Task task) {
		return taskRepository.save(task);
	}

	public Page<Task> getAllTasks() {
		return findAll(Pageable.unpaged());
	}

	public Page<Task> getTasks(int page, int size) {
		Pageable pageRequest = PageRequest.of(page, size);
		return findAll(pageRequest);
	}

	public Task getTaskById(UUID id) {
		Optional<Task> taskOptional = getTaskOptionalById(id);
		if (taskOptional.isEmpty()) {
			throw new EntityNotFoundException("Task with id " + id + " not found");
		}
		return taskOptional.get();
	}

	public void deleteTaskById(UUID id) {
		Optional<Task> taskOpt = getTaskOptionalById(id);
		if (taskOpt.isEmpty()) {
			return;
		}
		Task task = taskOpt.get();
		task.setStatus(TaskStatus.DELETED);
		saveTask(task);
	}

	public Page<Revision<Integer, Task>> findRevisions(UUID id) {
		return taskRepository.findRevisions(id, Pageable.unpaged());
	}

	private Page<Task> findAll(Pageable pageable) {
		return taskRepository.findByStatusNot(TaskStatus.DELETED, pageable);
	}

	private Optional<Task> getTaskOptionalById(UUID id) {
		return taskRepository.findByIdAndStatusNot(id, TaskStatus.DELETED);
	}
}

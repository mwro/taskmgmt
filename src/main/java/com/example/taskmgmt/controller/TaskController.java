package com.example.taskmgmt.controller;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.domain.Page;
import org.springframework.data.history.Revision;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.taskmgmt.dto.TaskDto;
import com.example.taskmgmt.model.Task;
import com.example.taskmgmt.service.TaskService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {
	private final TaskService taskService;

	@PostMapping
	public Task createTask(@RequestBody Task task) {
		return taskService.saveTask(task);
	}

	@GetMapping
	public Page<Task> getTasksPaged(@RequestParam Optional<Integer> page,
									@RequestParam Optional<Integer> size) {
		if (page.isEmpty() || size.isEmpty()) {
			return taskService.getAllTasks();
		}
		return taskService.getTasks(page.get(), size.get());
	}

	@PutMapping("/{id}")
	public Task updateTask(@PathVariable UUID id, @RequestBody TaskDto taskDto) {
		Task task = taskService.getTaskById(id);
		taskDto.getTitle().ifProvided(task::setTitle);
		taskDto.getDescription().ifProvided(task::setDescription);
		taskDto.getStatus().ifProvided(task::setStatus);
		return taskService.saveTask(task);
	}

	@GetMapping("/{id}")
	public Task getTaskById(@PathVariable UUID id) {
		return taskService.getTaskById(id);
	}

	@DeleteMapping("/{id}")
	public void deleteTask(@PathVariable UUID id) {
		taskService.deleteTaskById(id);
	}

	@GetMapping("/history/{id}")
	public Page<Revision<Integer, Task>> historyById(@PathVariable UUID id) {
		return taskService.findRevisions(id);
	}
}

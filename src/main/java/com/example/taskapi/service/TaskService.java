package com.example.taskapi.service;

import com.example.taskapi.dto.TaskRequest;
import com.example.taskapi.dto.TaskResponse;
import com.example.taskapi.exception.ResourceNotFoundException;
import com.example.taskapi.model.Task;
import com.example.taskapi.model.TaskStatus;
import com.example.taskapi.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service                    // Marks this as a Spring-managed service bean
@RequiredArgsConstructor    // Lombok: auto-generates a constructor for all final fields
public class TaskService {

    private final TaskRepository taskRepository;

    // GET all tasks (optional filter by status)
    public List<TaskResponse> getAllTasks(TaskStatus status) {
        List<Task> tasks = (status != null)
                ? taskRepository.findByStatus(status)
                : taskRepository.findAll();

        return tasks.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // GET one task by id
    public TaskResponse getTaskById(Long id) {
        Task task = findOrThrow(id);
        return toResponse(task);
    }

    // POST — create a new task
    public TaskResponse createTask(TaskRequest request) {
        Task task = new Task();
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        Task saved = taskRepository.save(task);
        return toResponse(saved);
    }

    // PUT — update an existing task
    public TaskResponse updateTask(Long id, TaskRequest request) {
        Task task = findOrThrow(id);
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());
        task.setPriority(request.getPriority());
        Task saved = taskRepository.save(task);
        return toResponse(saved);
    }

    // DELETE
    public void deleteTask(Long id) {
        findOrThrow(id);  // make sure it exists first
        taskRepository.deleteById(id);
    }

    // ── Helpers ──────────────────────────────────────────────

    // Find task or throw 404
    private Task findOrThrow(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + id));
    }

    // Convert Task entity → TaskResponse DTO
    private TaskResponse toResponse(Task task) {
        TaskResponse response = new TaskResponse();
        response.setId(task.getId());
        response.setTitle(task.getTitle());
        response.setDescription(task.getDescription());
        response.setStatus(task.getStatus());
        response.setPriority(task.getPriority());
        response.setCreatedAt(task.getCreatedAt());
        response.setUpdatedAt(task.getUpdatedAt());
        return response;
    }
}

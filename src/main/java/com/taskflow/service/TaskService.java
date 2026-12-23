
package com.taskflow.service;

import com.taskflow.dto.task.TaskRequest;
import com.taskflow.dto.task.TaskResponse;
import com.taskflow.entity.Task;
import com.taskflow.entity.TaskStatus;
import com.taskflow.entity.User;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskService(
            TaskRepository taskRepository,
            UserRepository userRepository) {

        this.taskRepository = taskRepository;
        this.userRepository = userRepository;
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new NoSuchElementException("User not found"));
    }

    private TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getPriority(),
                task.getStatus(),
                task.getDueDate(),
                task.getCreatedAt()
        );
    }

    // Create Task
    public TaskResponse createTask(
            TaskRequest request, String email) {

        User user = findUser(email);

        Task task = new Task();

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());

        task.setStatus(request.status() != null
                ? request.status()
                : TaskStatus.TODO);

        task.setUser(user);

        return toResponse(taskRepository.save(task));
    }

    // Get All Tasks
    @Transactional(readOnly = true)
    public List<TaskResponse> getAllTasks(String email) {

        User user = findUser(email);

        return taskRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    // Get Task By ID
    @Transactional(readOnly = true)
    public TaskResponse getTaskById(Long id, String email) {

        User user = findUser(email);

        Task task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new NoSuchElementException("Task not found"));

        return toResponse(task);
    }

    // Update Task
    public TaskResponse updateTask(
            Long id, TaskRequest request, String email) {

        User user = findUser(email);

        Task task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new NoSuchElementException("Task not found"));

        task.setTitle(request.title());
        task.setDescription(request.description());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());

        if (request.status() != null) {
            task.setStatus(request.status());
        }

        return toResponse(taskRepository.save(task));
    }

    // Delete Task
    public void deleteTask(Long id, String email) {

        User user = findUser(email);

        Task task = taskRepository
                .findByIdAndUserId(id, user.getId())
                .orElseThrow(() ->
                        new NoSuchElementException("Task not found"));

        taskRepository.delete(task);
    }

    // Search and Filter Tasks
    @Transactional(readOnly = true)
    public List<TaskResponse> searchTasks(
            String email, String keyword, TaskStatus status) {

        User user = findUser(email);

        String search = keyword == null
                ? ""
                : keyword.trim().toLowerCase(Locale.ROOT);

        return taskRepository.findByUserId(user.getId())
                .stream()
                .filter(task -> search.isEmpty()
                        || task.getTitle()
                                .toLowerCase(Locale.ROOT)
                                .contains(search))
                .filter(task -> status == null
                        || task.getStatus() == status)
                .map(this::toResponse)
                .toList();
    }
}

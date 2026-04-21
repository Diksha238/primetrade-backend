package com.primetrade.app.task;

import com.primetrade.app.exception.ResourceNotFoundException;
import com.primetrade.app.exception.UnauthorizedAccessException;
import com.primetrade.app.user.Role;
import com.primetrade.app.user.User;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<TaskResponse> getAllTasks(User currentUser) {
        List<Task> tasks;
        if (currentUser.getRole() == Role.ADMIN) {
            tasks = taskRepository.findAll();
        } else {
            tasks = taskRepository.findByUserId(currentUser.getId());
        }
        return tasks.stream().map(TaskResponse::fromTask).collect(Collectors.toList());
    }

    public TaskResponse getTaskById(Long taskId, User currentUser) {
        Task task = findTaskOrThrow(taskId);
        if (currentUser.getRole() != Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You don't have access to this task");
        }
        return TaskResponse.fromTask(task);
    }

    public TaskResponse createTask(TaskRequest request, User currentUser) {
        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus() != null ? request.getStatus() : TaskStatus.TODO)
                .user(currentUser)
                .build();
        return TaskResponse.fromTask(taskRepository.save(task));
    }

    public TaskResponse updateTask(Long taskId, TaskRequest request, User currentUser) {
        Task task = findTaskOrThrow(taskId);
        if (currentUser.getRole() != Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You don't have permission to update this task");
        }
        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        if (request.getStatus() != null) task.setStatus(request.getStatus());
        return TaskResponse.fromTask(taskRepository.save(task));
    }

    public void deleteTask(Long taskId, User currentUser) {
        Task task = findTaskOrThrow(taskId);
        if (currentUser.getRole() != Role.ADMIN && !task.getUser().getId().equals(currentUser.getId())) {
            throw new UnauthorizedAccessException("You don't have permission to delete this task");
        }
        taskRepository.delete(task);
    }

    private Task findTaskOrThrow(Long taskId) {
        return taskRepository.findById(taskId)
                .orElseThrow(() -> new ResourceNotFoundException("Task not found with id: " + taskId));
    }
}
package com.primetrade.app.task;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

class TaskRequest {
    @NotBlank(message = "Title is required")
    private String title;
    private String description;
    private TaskStatus status;

    public TaskRequest() {}
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setStatus(TaskStatus status) { this.status = status; }
}

class TaskResponse {
    private Long id;
    private String title;
    private String description;
    private TaskStatus status;
    private Long userId;
    private String userName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public TaskResponse() {}
    public TaskResponse(Long id, String title, String description, TaskStatus status,
                        Long userId, String userName, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id; this.title = title; this.description = description;
        this.status = status; this.userId = userId; this.userName = userName;
        this.createdAt = createdAt; this.updatedAt = updatedAt;
    }

    public static TaskResponse fromTask(Task task) {
        return new TaskResponse(
                task.getId(), task.getTitle(), task.getDescription(), task.getStatus(),
                task.getUser().getId(), task.getUser().getName(),
                task.getCreatedAt(), task.getUpdatedAt()
        );
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public TaskStatus getStatus() { return status; }
    public Long getUserId() { return userId; }
    public String getUserName() { return userName; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }

    public static Builder builder() { return new Builder(); }
    public static class Builder {
        private Long id; private String title; private String description;
        private TaskStatus status; private Long userId; private String userName;
        private LocalDateTime createdAt; private LocalDateTime updatedAt;
        public Builder id(Long id) { this.id = id; return this; }
        public Builder title(String t) { this.title = t; return this; }
        public Builder description(String d) { this.description = d; return this; }
        public Builder status(TaskStatus s) { this.status = s; return this; }
        public Builder userId(Long u) { this.userId = u; return this; }
        public Builder userName(String u) { this.userName = u; return this; }
        public Builder createdAt(LocalDateTime c) { this.createdAt = c; return this; }
        public Builder updatedAt(LocalDateTime u) { this.updatedAt = u; return this; }
        public TaskResponse build() {
            return new TaskResponse(id, title, description, status, userId, userName, createdAt, updatedAt);
        }
    }
}
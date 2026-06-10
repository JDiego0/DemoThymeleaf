package com.demo.tasks.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Task {

    private Long id;

    @NotBlank(message = "El título no puede estar vacío")
    @Size(max = 100, message = "El título no puede superar 100 caracteres")
    private String title;

    @Size(max = 300, message = "La descripción no puede superar 300 caracteres")
    private String description;

    private boolean completed;
    private Priority priority;

    public enum Priority {
        ALTA, MEDIA, BAJA
    }

    public Task() {
        this.priority = Priority.MEDIA;
        this.completed = false;
    }

    public Task(Long id, String title, String description, Priority priority) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.completed = false;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }
}

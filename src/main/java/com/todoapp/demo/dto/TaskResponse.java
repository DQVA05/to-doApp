package com.todoapp.demo.dto;

import java.time.LocalDateTime;

import com.todoapp.demo.model.Task;

/** Representación de una tarea que devuelve la API. */
public record TaskResponse(Long id, String title, String description, boolean completed, LocalDateTime createdAt) {

    public static TaskResponse from(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(),
                task.isCompleted(), task.getCreatedAt());
    }
}

package com.planificador.planificador_backend.dto;

import com.planificador.planificador_backend.model.Task;

import java.time.LocalDate;

public record TaskResponse(
        Long id,
        String name,
        String description,
        String projectName,
        String priority,
        LocalDate dueDate,
        String status
){
    public static TaskResponse fromEntity(Task task) {

        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getDescription(),
                task.getProjectName(),
                task.getPriority(),
                task.getDueDate(),
                task.getStatus()
        );
    }
}

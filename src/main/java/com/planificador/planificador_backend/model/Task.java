package com.planificador.planificador_backend.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name="task")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacio")
    @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String name;

    @Size(max = 2000)
    @Column(length = 2000)
    private String description;

    @NotBlank(message = "El proyecto es requerido")
    @Size(max = 120)
    @Column(name = "project_name", nullable = false, length = 120)
    private String projectName;


    @NotBlank(message = "La prioridad es requerida")
    @Pattern(
            regexp = "Urgente|Importante|Delegar|Secundario",
            message = "La prioridad no es válida"
    )
    @Column(nullable = false, length = 30)
    private String priority;

    @NotNull(message = "La fecha de entrega es requerida")
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @NotBlank(message = "El estado es requerido")
    @Pattern(
            regexp = "PENDING|IN_PROGRESS|DONE",
            message = "El estado no es válido"
    )
    @Column(nullable = false, length = 20)
    private String status;

    public Task() {
    }

    public Task(Long id, String name, String description, String projectName, String priority, LocalDate dueDate, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.projectName = projectName;
        this.priority = priority;
        this.dueDate = dueDate;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getProjectName() {
        return projectName;
    }

    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

package com.planificador.planificador_backend.controller;

import com.planificador.planificador_backend.dto.TaskRequest;
import com.planificador.planificador_backend.dto.TaskResponse;
import com.planificador.planificador_backend.service.TaskService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {

        this.taskService = taskService;
    }

    // GET: listar todas las tareas
    @GetMapping
    public ResponseEntity<List<TaskResponse>> findAll() {
        return ResponseEntity.ok(
                taskService.findAll()
        );
    }

    // GET: consultar una tarea por ID
    @GetMapping("/{id}")
    public ResponseEntity<TaskResponse> findById(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                taskService.findById(id)
        );
    }

    // POST: crear una tarea
    @PostMapping
    public ResponseEntity<TaskResponse> create(
            @Valid @RequestBody TaskRequest request) {
        TaskResponse response = taskService.create(request);
        URI location = URI.create(
                "/api/tasks/" + response.id()
        );
        return ResponseEntity
                .created(location)
                .body(response);
    }

    // PUT: actualizar una tarea
    @PutMapping("/{id}")
    public ResponseEntity<TaskResponse> update(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request) {
        return ResponseEntity.ok(
                taskService.update(id, request)
        );
    }

    // DELETE: eliminar una tarea
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable Long id) {
        taskService.delete(id);
        return ResponseEntity
                .noContent()
                .build();
    }
}

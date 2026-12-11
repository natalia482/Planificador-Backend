package com.planificador.planificador_backend.service;

import com.planificador.planificador_backend.dto.TaskRequest;
import com.planificador.planificador_backend.dto.TaskResponse;
import com.planificador.planificador_backend.exception.TaskNotFoundException;
import com.planificador.planificador_backend.model.Task;
import com.planificador.planificador_backend.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Listar todas las tareas
    @Transactional(readOnly = true)
    public List<TaskResponse> findAll() {
        return taskRepository.findAll()
                .stream()
                .map(TaskResponse::fromEntity)
                .toList();
    }

    // Consultar una tarea por ID
    @Transactional(readOnly = true)
    public TaskResponse findById(Long id) {
        Task task = findEntity(id);
        return TaskResponse.fromEntity(task);
    }

    // Crear una tarea
    public TaskResponse create(TaskRequest request) {
        Task task = new Task();
        applyRequest(task, request);
        Task savedTask = taskRepository.save(task);
        return TaskResponse.fromEntity(savedTask);
    }

    // Actualizar una tarea
    public TaskResponse update(Long id, TaskRequest request) {
        Task task = findEntity(id);
        applyRequest(task, request);
        Task updatedTask = taskRepository.save(task);
        return TaskResponse.fromEntity(updatedTask);
    }

    // Eliminar una tarea
    public void delete(Long id) {
        Task task = findEntity(id);
        taskRepository.delete(task);
    }

    // Buscar la entidad o lanzar una excepción
    private Task findEntity(Long id) {
        return taskRepository.findById(id)
                .orElseThrow(
                        () -> new TaskNotFoundException(id)
                );
    }

    // Asignar los datos recibidos
    private void applyRequest(Task task, TaskRequest request) {
        task.setName(request.name().trim());
        task.setDescription(
                request.description() == null
                        ? ""
                        : request.description().trim()
        );

        task.setProjectName(request.projectName().trim());
        task.setPriority(request.priority());
        task.setDueDate(request.dueDate());
        task.setStatus(request.status());
    }
}
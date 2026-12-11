package com.planificador.planificador_backend.exception;

public class TaskNotFoundException extends RuntimeException{
    public TaskNotFoundException(Long id){
        super("No se encontro la tarea con ID: " + id);
    }
}

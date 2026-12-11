package com.planificador.planificador_backend.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record TaskRequest(

        @NotBlank(message = "El nombre no puede estar vacío")
        @Size(max = 150)
        String name,

        @Size(max = 2000)
        String description,

        @NotBlank(message = "El proyecto es requerido")
        @Size(max = 120)
        String projectName,

        @NotBlank(message = "La prioridad es requerida")
        @Pattern(
                regexp = "Urgente|Importante|Delegar|Secundario",
                message = "La prioridad no es válida"
        )
        String priority,

        @NotNull(message = "La fecha de entrega es requerida")
        LocalDate dueDate,

        @NotBlank(message = "El estado es requerido")
        @Pattern(
                regexp = "PENDING|IN_PROGRESS|DONE",
                message = "El estado no es válido"
        )
        String status

) {
}
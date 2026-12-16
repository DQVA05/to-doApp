package com.todoapp.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Datos que envía el cliente para crear o modificar una tarea. */
public record TaskRequest(
        @NotBlank(message = "El título es obligatorio")
        @Size(max = 120, message = "El título admite como máximo 120 caracteres")
        String title,

        @Size(max = 500, message = "La descripción admite como máximo 500 caracteres")
        String description,

        Boolean completed) {
}

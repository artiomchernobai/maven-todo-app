package com.example.todo.task;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

record TaskRequest(
        @Schema(example = "Сдать проект") @NotBlank @Size(max = 160) String title,
        @Size(max = 2000) String description,
        TaskStatus status,
        @NotNull TaskPriority priority,
        LocalDate dueDate,
        @Schema(description = "ID существующей категории", example = "1")
        @NotNull @Positive Long categoryId
) {
}

package com.example.taskapi.dto;

import com.example.taskapi.model.TaskPriority;
import com.example.taskapi.model.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data   // Lombok: generates getters/setters
public class TaskRequest {

    @NotBlank(message = "Title must not be blank")
    private String title;

    private String description;  // optional

    @NotNull(message = "Status is required")
    private TaskStatus status;

    @NotNull(message = "Priority is required")
    private TaskPriority priority;
}

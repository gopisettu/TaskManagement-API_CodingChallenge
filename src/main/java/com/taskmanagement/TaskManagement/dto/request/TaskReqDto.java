package com.taskmanagement.TaskManagement.dto.request;

import com.taskmanagement.TaskManagement.enums.Priority;
import com.taskmanagement.TaskManagement.enums.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record TaskReqDto(

        @NotBlank(message = "Title is mandatory")
        String title,

        String description,

        @NotNull(message = "Due date is mandatory")

        LocalDate dueDate,

        @NotNull(message = "Priority is mandatory")
        Priority priority,

        @NotNull(message = "Status is mandatory")
        Status status
) {
}

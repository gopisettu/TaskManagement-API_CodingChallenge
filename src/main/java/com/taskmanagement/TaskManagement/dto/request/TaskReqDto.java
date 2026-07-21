package com.taskmanagement.TaskManagement.dto.request;

import com.taskmanagement.TaskManagement.enums.Priority;
import com.taskmanagement.TaskManagement.enums.Status;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record TaskReqDto(

        @NotBlank(message = "Title is mandatory")
        @Size(min = 3, max = 50, message = "Title must be between 3 and 50 characters")
        @Pattern(regexp = "^[A-Za-z0-9 ]+$",
                message = "Title can contain only letters, numbers and spaces")
        String title,

        @Size(max = 500, message = "Description should not exceed 500 characters")
        String description,

        @NotNull(message = "Due date is mandatory")
        @FutureOrPresent(message = "Due date must be today or a future date")
        LocalDate dueDate,

        @NotNull(message = "Priority is mandatory")
        Priority priority,

        @NotNull(message = "Status is mandatory")
        Status status
) {
}
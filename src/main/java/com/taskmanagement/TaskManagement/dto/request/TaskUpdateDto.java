package com.taskmanagement.TaskManagement.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record TaskUpdateDto(

        @NotBlank(message = "Title is mandatory")
        @Size(min = 3, max = 50, message = "Title must be between 3 and 50 characters")
        @Pattern(
                regexp = "^[A-Za-z0-9 ]+$",
                message = "Title can contain only letters, numbers and spaces"
        )
        String title,

        @Size(max = 500, message = "Description should not exceed 500 characters")
        String description

) {
}
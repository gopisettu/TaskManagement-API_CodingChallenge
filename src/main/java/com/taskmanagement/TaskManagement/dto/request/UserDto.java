package com.taskmanagement.TaskManagement.dto.request;

import com.taskmanagement.TaskManagement.enums.Role;
import jakarta.validation.constraints.NotBlank;

public record UserDto(

        @NotBlank(message = "Username is required")
        String username,

        @NotBlank(message = "Password is required")
        String password,
         @NotBlank(message = "Roleis required")
        Role role


) {
}

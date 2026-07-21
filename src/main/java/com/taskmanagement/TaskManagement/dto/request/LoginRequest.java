package com.taskmanagement.TaskManagement.dto.request;

public record LoginRequest(
        String username,
        String password
) {
}
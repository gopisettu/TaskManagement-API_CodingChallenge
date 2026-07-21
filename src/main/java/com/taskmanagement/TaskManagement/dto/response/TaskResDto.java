package com.taskmanagement.TaskManagement.dto.response;

import com.taskmanagement.TaskManagement.enums.Priority;
import com.taskmanagement.TaskManagement.enums.Status;

import java.time.LocalDate;

public record TaskResDto(

        Long id,

        String title,

        String description,

        LocalDate dueDate,

        Priority priority,

        Status status

) {
}
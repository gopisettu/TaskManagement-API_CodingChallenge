package com.taskmanagement.TaskManagement.mapper.dtoToentity;

import com.taskmanagement.TaskManagement.dto.request.TaskReqDto;
import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.model.Task;
import org.springframework.stereotype.Component;

@Component

public class TaskMapper {
    public Task mapTaskDtoToEntity(TaskReqDto taskReqDto,Task task){
        task.setTitle(taskReqDto.title());
        task.setDescription(taskReqDto.description());
        task.setStatus(taskReqDto.status());
        task.setDueDate(taskReqDto.dueDate());
        task.setPriority(taskReqDto.priority());
        return  task;
    }

    public TaskResDto mapTaskEntityToDto(Task task) {

        return new TaskResDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }


    public TaskResDto toTaskResDto(Task task) {
        return new TaskResDto(
                task.getId(),
                task.getTitle(),
                task.getDescription(),
                task.getDueDate(),
                task.getPriority(),
                task.getStatus()
        );
    }
}

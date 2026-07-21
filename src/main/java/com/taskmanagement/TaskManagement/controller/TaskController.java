package com.taskmanagement.TaskManagement.controller;

import com.taskmanagement.TaskManagement.dto.request.TaskReqDto;
import com.taskmanagement.TaskManagement.dto.request.TaskUpdateDto;
import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.exception.ResourceNotFoundException;
import com.taskmanagement.TaskManagement.model.User;
import com.taskmanagement.TaskManagement.repository.UserRepository;
import com.taskmanagement.TaskManagement.service.TaskService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/task")
@AllArgsConstructor
public class TaskController {
    private final TaskService taskService;
    @PostMapping("/add-task/{username}")
    public void addTask(  @PathVariable String username,@Valid @RequestBody TaskReqDto taskReqDto){
        taskService.addTask(username,taskReqDto);
    }
    @GetMapping("/getAll-task/{username}")
    public List<TaskResDto> getAllTask( @PathVariable String username, @Valid @RequestParam(required = false,defaultValue = "3") Integer page,
                                   @RequestParam(required = false,defaultValue = "3") Integer size){
        return taskService.getAllTask(username,page,size);
    }
    @GetMapping("/getById-task/{username}")
    public TaskResDto getAllTaskById( @PathVariable String username, @Valid @RequestParam Long idTask){
        return  taskService.getAllTaskById(username,idTask);
    }
    @PutMapping("/updateTask-byId/{username}")
    public void updateTask(  @PathVariable String username,@RequestParam Long idTask, @Valid@RequestBody TaskUpdateDto taskUpdateDto){
        taskService.updateTask(username,idTask,taskUpdateDto);
    }
    @DeleteMapping("/softDelete-taskById/{username}")
    public void softDelete( @PathVariable String username, @Valid @RequestParam Long idTask){
        taskService.softDelete(username,idTask);
    }
}

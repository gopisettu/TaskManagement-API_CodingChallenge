package com.taskmanagement.TaskManagement.service;

import com.taskmanagement.TaskManagement.dto.request.TaskReqDto;
import com.taskmanagement.TaskManagement.dto.request.TaskUpdateDto;
import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.exception.ResourceNotFoundException;
import com.taskmanagement.TaskManagement.mapper.dtoToentity.TaskMapper;
import com.taskmanagement.TaskManagement.model.Task;
import com.taskmanagement.TaskManagement.model.User;
import com.taskmanagement.TaskManagement.repository.TaskRepository;
import com.taskmanagement.TaskManagement.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {
    private final UserRepository userRepository;
    private  final TaskMapper taskMapper;
    private final TaskRepository taskRepository;

    public void addTask(String username, TaskReqDto taskReqDto) {
        User user=userRepository.findByUserUsername(username)
                .orElseThrow(()->new ResourceNotFoundException("User name not found"));
        Task task=new Task();
         task =taskMapper.mapTaskDtoToEntity(taskReqDto,task);
         task.setUser(user);
         taskRepository.save(task);

    }


    public List<TaskResDto> getAllTask(String username,Integer page, Integer size) {
        User user=userRepository.findByUserUsername(username)
                .orElseThrow(()->new ResourceNotFoundException("User name not found"));
        Pageable pageable = PageRequest.of(page, size);

        Page<Task> taskPage = taskRepository.getAllTask(pageable);

        return taskPage.getContent()
                .stream()
                .map(taskMapper::toTaskResDto)
                .toList();
    }

    public TaskResDto getAllTaskById(String username, Long idTask) {
        User user=userRepository.findByUserUsername(username)
                .orElseThrow(()->new ResourceNotFoundException("User name not found"));

        return taskRepository.getAllTaskById(idTask)
                .orElseThrow(()->new RuntimeException("Task id Not found"));
    }

    public void updateTask(String username, Long idTask, TaskUpdateDto taskUpdateDto) {
        User user=userRepository.findByUserUsername(username)
                .orElseThrow(()->new ResourceNotFoundException("User name not found"));
        Task task=taskRepository.findById(idTask).orElseThrow(()->new ResourceNotFoundException("Task Id not found"));
         task.setTitle(taskUpdateDto.title());
         task.setDescription(taskUpdateDto.description());
         taskRepository.save(task);

    }

    public void softDelete(String username, Long idTask) {
        User user=userRepository.findByUserUsername(username)
                .orElseThrow(()->new ResourceNotFoundException("User name not found"));
        Task task=taskRepository.findById(idTask).orElseThrow(()->new ResourceNotFoundException("Task Id not found"));
     task.setActive(false);
     taskRepository.save(task);
    }
}

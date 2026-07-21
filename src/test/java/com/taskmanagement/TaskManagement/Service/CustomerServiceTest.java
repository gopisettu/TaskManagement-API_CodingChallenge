package com.taskmanagement.TaskManagement.Service;

import com.taskmanagement.TaskManagement.dto.request.TaskReqDto;
import com.taskmanagement.TaskManagement.dto.request.TaskUpdateDto;
import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.enums.Priority;
import com.taskmanagement.TaskManagement.enums.Status;
import com.taskmanagement.TaskManagement.exception.ResourceNotFoundException;
import com.taskmanagement.TaskManagement.mapper.dtoToentity.TaskMapper;
import com.taskmanagement.TaskManagement.model.Task;
import com.taskmanagement.TaskManagement.model.User;
import com.taskmanagement.TaskManagement.repository.TaskRepository;
import com.taskmanagement.TaskManagement.repository.UserRepository;
import com.taskmanagement.TaskManagement.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class CustomerServiceTest {

    @InjectMocks
    private TaskService taskService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private TaskMapper taskMapper;

    private User user;
    private Task task;

    @BeforeEach
    void init() {
        user = new User();
        user.setId(1L);
        user.setUsername("gopi");

        task = new Task();
        task.setId(1L);
        task.setTitle("Learn Spring");
        task.setDescription("Complete Mockito");
        task.setActive(true);
    }

    @Test
    void getTaskByIdTest() {

        TaskResDto taskResDto = new TaskResDto(
                1L,
                "Learn Spring",
                "Complete Mockito",
                LocalDate.now().plusDays(5),
                Priority.HIGH,
                Status.PENDING
        );

        when(userRepository.findByUserUsername("gopi"))
                .thenReturn(Optional.of(user));

        when(taskRepository.getAllTaskById(1L))
                .thenReturn(Optional.of(taskResDto));

        TaskResDto result = taskService.getAllTaskById("gopi", 1L);

        assertEquals(taskResDto, result);

        verify(userRepository, times(1)).findByUserUsername("gopi");
        verify(taskRepository, times(1)).getAllTaskById(1L);
    }



    @Test
    void updateTaskTest() {

        TaskUpdateDto dto =
                new TaskUpdateDto("Updated Title", "Updated Description");

        when(userRepository.findByUserUsername("gopi"))
                .thenReturn(Optional.of(user));

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.updateTask("gopi", 1L, dto);

        assertEquals("Updated Title", task.getTitle());
        assertEquals("Updated Description", task.getDescription());

        verify(taskRepository).save(task);
    }


    @Test
    void softDeleteTest() {

        when(userRepository.findByUserUsername("gopi"))
                .thenReturn(Optional.of(user));

        when(taskRepository.findById(1L))
                .thenReturn(Optional.of(task));

        taskService.softDelete("gopi", 1L);

        assertFalse(task.getActive());

        verify(taskRepository).save(task);
    }

//    @Test
//    void getAllTaskTest() {
//
//        Pageable pageable = PageRequest.of(0, 2);
//
//        when(userRepository.findByUserUsername("gopi"))
//                .thenReturn(Optional.of(user));
//
//        List<TaskResDto> taskList = mock(List.class);
//
//        when(taskRepository.getAllTask(pageable))
//                .thenReturn(taskList);
//
//        List<TaskResDto> result = taskService.getAllTask("gopi", 0, 2);
//
//        assertEquals(taskList, result);
//
//        verify(userRepository, times(1)).findByUserUsername("gopi");
//        verify(taskRepository, times(1)).getAllTask(pageable);
//    }

}
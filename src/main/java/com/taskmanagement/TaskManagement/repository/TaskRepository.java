package com.taskmanagement.TaskManagement.repository;

import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.model.Task;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task,Long> {
@Query("""
SELECT  t FROM Task t
""")
    List<TaskResDto> getAllTask(Pageable pageable);

    Optional<TaskResDto> getAllTaskById(Long idTask);
}

package com.taskmanagement.TaskManagement.repository;

import com.taskmanagement.TaskManagement.dto.request.UserDto;
import com.taskmanagement.TaskManagement.dto.response.TaskResDto;
import com.taskmanagement.TaskManagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;



import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {
    @Query("""
Select  u from User u where u.username=?1

""")
    Optional<User> findByUserUsername(String username);

    Optional<User> findByUsername(String username);
}

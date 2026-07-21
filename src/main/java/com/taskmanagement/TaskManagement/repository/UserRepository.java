package com.taskmanagement.TaskManagement.repository;

import com.taskmanagement.TaskManagement.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
}

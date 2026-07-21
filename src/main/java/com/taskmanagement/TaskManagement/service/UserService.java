package com.taskmanagement.TaskManagement.service;

import com.taskmanagement.TaskManagement.dto.request.UserDto;
import com.taskmanagement.TaskManagement.mapper.dtoToentity.UserMapper;
import com.taskmanagement.TaskManagement.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;

    public void addAdmin(UserDto userDto) {

        userRepository.save(userMapper.mapToUser(userDto));

    }
}

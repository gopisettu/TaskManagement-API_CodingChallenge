package com.taskmanagement.TaskManagement.mapper.dtoToentity;



import com.taskmanagement.TaskManagement.dto.request.UserDto;
import com.taskmanagement.TaskManagement.model.User;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class UserMapper {
    private  final PasswordEncoder passwordEncoder;

    public User mapToUser(UserDto dto) {

        User user = new User();

        user.setUsername(dto.username());
        user.setPassword(passwordEncoder.encode(dto.password()));
        user.setRole(dto.role());

        return user;
    }
}
package com.taskmanagement.TaskManagement.controller;

import com.taskmanagement.TaskManagement.dto.request.UserDto;
import com.taskmanagement.TaskManagement.service.UserService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/admin")
@AllArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/addUser")
    public void addAdmin(@RequestBody UserDto userDto){
        userService.addAdmin(userDto);
    }
}

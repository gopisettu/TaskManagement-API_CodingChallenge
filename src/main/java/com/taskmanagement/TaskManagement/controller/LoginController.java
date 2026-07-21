package com.taskmanagement.TaskManagement.controller;

import com.taskmanagement.TaskManagement.dto.request.LoginRequest;
import com.taskmanagement.TaskManagement.dto.response.LoginResponse;
import com.taskmanagement.TaskManagement.service.AuthService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class LoginController {

    private final AuthService authService;

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return authService.login(request);
    }
}
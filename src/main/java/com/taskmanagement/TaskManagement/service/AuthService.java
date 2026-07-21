package com.taskmanagement.TaskManagement.service;

import com.taskmanagement.TaskManagement.dto.request.LoginRequest;
import com.taskmanagement.TaskManagement.dto.response.LoginResponse;
import com.taskmanagement.TaskManagement.utility.JwtUtility;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final MyUserAuthenticationService myUserAuthenticationService;
    private final JwtUtility jwtUtility;

    public LoginResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.username(),
                        request.password()
                )
        );

        UserDetails user = myUserAuthenticationService
                .loadUserByUsername(request.username());

        String token = jwtUtility.generateToken(user);

        return new LoginResponse(token);
    }
}
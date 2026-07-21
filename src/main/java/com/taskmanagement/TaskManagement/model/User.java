package com.taskmanagement.TaskManagement.model;

import com.taskmanagement.TaskManagement.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
    @NotBlank(message = "Username is required")
    @Column(nullable=false,unique = true)
    private  String username;
    @NotBlank(message = "Password is required")
    @Column(nullable=false)
     private String password;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
     private Role role;
    boolean isActive;
}

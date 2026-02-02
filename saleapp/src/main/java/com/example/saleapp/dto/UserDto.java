package com.example.saleapp.dto;

import com.example.saleapp.entity.User;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserDto {
    private Long id;
    private String username;
    private String fullname;
    private User.Role role;
    private String email;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}


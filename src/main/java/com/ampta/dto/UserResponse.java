package com.ampta.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {

    private String userId;
    private String username;
    private String email;
    private RoleResponse role;
    private Map<String, Object> profileData;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

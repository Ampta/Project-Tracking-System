package com.ampta.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberResponse {

    private String memberId;
    private String projectId;
    private String userId;
    private String username;
    private String email;
    private String roleInProject;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

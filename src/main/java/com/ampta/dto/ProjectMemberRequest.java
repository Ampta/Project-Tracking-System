package com.ampta.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProjectMemberRequest {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Role in project is required")
    private String roleInProject;
}

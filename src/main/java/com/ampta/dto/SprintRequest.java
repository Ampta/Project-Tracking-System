package com.ampta.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SprintRequest {

    @NotBlank(message = "Sprint name is required")
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private String goal;
    private Map<String, Object> metadata;
}

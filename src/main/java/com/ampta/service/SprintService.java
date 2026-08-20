package com.ampta.service;

import com.ampta.dto.SprintRequest;
import com.ampta.dto.SprintResponse;

import java.util.List;

public interface SprintService {
    SprintResponse createSprint(String projectId, SprintRequest request);
    List<SprintResponse> getSprintsByProjectId(String projectId);
    SprintResponse getSprintById(String sprintId);
    SprintResponse updateSprint(String sprintId, SprintRequest request);
    void deleteSprint(String sprintId);
}

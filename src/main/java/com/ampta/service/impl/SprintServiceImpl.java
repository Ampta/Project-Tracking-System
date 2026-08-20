package com.ampta.service.impl;

import com.ampta.dto.SprintRequest;
import com.ampta.dto.SprintResponse;
import com.ampta.entity.Project;
import com.ampta.entity.Sprint;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.ProjectRepository;
import com.ampta.repository.SprintRepository;
import com.ampta.service.SprintService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class SprintServiceImpl implements SprintService {

    private final SprintRepository sprintRepository;
    private final ProjectRepository projectRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public SprintResponse createSprint(String projectId, SprintRequest request) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + projectId));

        Sprint sprint = modelMapper.map(request, Sprint.class);
        sprint.setProject(project);

        Sprint savedSprint = sprintRepository.save(sprint);
        log.info("Created sprint: {} (ID: {}) for project: {}", savedSprint.getName(), savedSprint.getSprintId(), projectId);
        return modelMapper.map(savedSprint, SprintResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SprintResponse> getSprintsByProjectId(String projectId) {
        if(!projectRepository.existsById(projectId)){
            throw new ResourceNotFoundException("Project not found with ID: " + projectId);
        }

        return sprintRepository.findByProject_ProjectId(projectId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SprintResponse getSprintById(String sprintId) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint not found with ID: " + sprintId));

        return mapToResponse(sprint);
    }

    @Override
    @Transactional
    public SprintResponse updateSprint(String sprintId, SprintRequest request) {
        Sprint existingSprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint not found with ID: " + sprintId));

        existingSprint.setName(request.getName());
        existingSprint.setStartDate(request.getStartDate());
        existingSprint.setEndDate(request.getEndDate());
        existingSprint.setGoal(request.getGoal());
        existingSprint.setMetadata(request.getMetadata());

        Sprint updatedSprint = sprintRepository.save(existingSprint);
        log.info("Updated sprint ID: {}", sprintId);

        return mapToResponse(updatedSprint);
    }

    @Override
    public void deleteSprint(String sprintId) {
        Sprint sprint = sprintRepository.findById(sprintId)
                .orElseThrow(() -> new ResourceNotFoundException("Sprint not found with ID: " + sprintId));

        sprintRepository.delete(sprint);
        log.info("Deleted sprint ID: {}", sprintId);

    }

    private SprintResponse mapToResponse(Sprint sprint) {
        SprintResponse response = modelMapper.map(sprint, SprintResponse.class);
        if (sprint.getProject() != null) {
            response.setProjectId(sprint.getProject().getProjectId());
        }
        return response;
    }
}

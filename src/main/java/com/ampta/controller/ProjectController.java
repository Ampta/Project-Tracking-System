package com.ampta.controller;

import com.ampta.dto.*;
import com.ampta.service.ProjectService;
import com.ampta.service.SprintService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/projects")
@Slf4j
public class ProjectController {

    private final ProjectService projectService;
    private final SprintService sprintService;

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createProject(@Valid @RequestBody ProjectRequest request){
        log.info("REST request to create project: {}", request.getProjectName());
        ProjectResponse response = projectService.createProject(request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Project created successfully", response), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllProjects(){
        log.info("REST request to get all projects");
        List<ProjectResponse> response = projectService.getAllProjects();
        return ResponseEntity.ok(new ApiResponse<>(true, "Projects retrieved successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<?>> getProjectById(@PathVariable String id){
        log.info("REST request to get project by ID: {}", id);
        ProjectResponse response = projectService.getProjectById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Project retrieved successfully", response));
    }

    @PostMapping("/{id}/members")
    public ResponseEntity<ApiResponse<?>> addMemberToProject(
            @PathVariable String id,
            @Valid @RequestBody ProjectMemberRequest request
    ){
        log.info("REST request to add user {} to project {}", request.getUserId(), id);
        ProjectMemberResponse response = projectService.addMemberToProject(id, request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Member added to project successfully", request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}/members")
    public ResponseEntity<ApiResponse<?>> getProjectMembers(@PathVariable String id){
        log.info("REST request to get members for project: {}", id);
        List<ProjectMemberResponse> response = projectService.getProjectMembers(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Project members retrieved successfully", response));
    }

    @PostMapping("/{id}/sprints")
    public ResponseEntity<ApiResponse<?>> createSprint(
            @PathVariable String id,
            @Valid @RequestBody SprintRequest request
    ){
        log.info("REST request to create sprint under project: {}", id);
        SprintResponse response = sprintService.createSprint(id, request);
        return new ResponseEntity<>(new ApiResponse<>(true, "Sprint created successfully", request), HttpStatus.CREATED);
    }

    @GetMapping("/{id}/sprints")
    public ResponseEntity<ApiResponse<?>> getSprintsByProjectId(@PathVariable String id){
        log.info("REST request to list sprints for project: {}", id);
        List<SprintResponse> response = sprintService.getSprintsByProjectId(id);

        return ResponseEntity.ok(new ApiResponse<>(true, "Sprints retrieved successfully", response));
    }
}


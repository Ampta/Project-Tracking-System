package com.ampta.service.impl;

import com.ampta.dto.ProjectMemberRequest;
import com.ampta.dto.ProjectMemberResponse;
import com.ampta.dto.ProjectRequest;
import com.ampta.dto.ProjectResponse;
import com.ampta.entity.Project;
import com.ampta.entity.ProjectMember;
import com.ampta.entity.User;
import com.ampta.exception.ResourceAlreadyExistsException;
import com.ampta.exception.ResourceNotFoundException;
import com.ampta.repository.ProjectMemberRepository;
import com.ampta.repository.ProjectRepository;
import com.ampta.repository.UserRepository;
import com.ampta.service.ProjectService;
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
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final ProjectMemberRepository projectMemberRepository;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    @Transactional
    public ProjectResponse createProject(ProjectRequest request) {
        Project project = modelMapper.map(request, Project.class);
        Project savedProject = projectRepository.save(project);
        log.info("Created project: {} (ID: {})", savedProject.getProjectName(), savedProject.getProjectId());
        return modelMapper.map(savedProject, ProjectResponse.class);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponse> getAllProjects() {
        return projectRepository.findAll()
                .stream()
                .map(project -> modelMapper.map(project, ProjectResponse.class))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public ProjectResponse getProjectById(String projectId) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + projectId));

        return modelMapper.map(project, ProjectResponse.class);
    }

    @Override
    @Transactional
    public ProjectMemberResponse addMemberToProject(String projectId, ProjectMemberRequest request) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found with ID: " + projectId));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with ID: " + request.getUserId()));

        if(projectMemberRepository.existsByProject_ProjectIdAndUser_UserId(projectId, request.getUserId())){
            throw new ResourceAlreadyExistsException("User is already a member of this project");
        }

        ProjectMember member = new ProjectMember();
        member.setProject(project);
        member.setUser(user);
        member.setRoleInProject(request.getRoleInProject());

        ProjectMember savedMember = projectMemberRepository.save(member);
        log.info("Added user {} to project {} as {}", user.getUsername(), projectId, request.getRoleInProject());
        return mapToMemberResponse(savedMember);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProjectMemberResponse> getProjectMembers(String projectId) {
        if(!projectRepository.existsById(projectId)){
            throw new ResourceNotFoundException("Project not found with ID: " + projectId);
        }

        return projectMemberRepository.findByProject_ProjectId(projectId)
                .stream()
                .map(this::mapToMemberResponse)
                .collect(Collectors.toList());
    }

    private ProjectMemberResponse mapToMemberResponse(ProjectMember member) {
        ProjectMemberResponse response = new ProjectMemberResponse();
        response.setMemberId(member.getMemberId());
        if (member.getProject() != null) {
            response.setProjectId(member.getProject().getProjectId());
        }
        if (member.getUser() != null) {
            response.setUserId(member.getUser().getUserId());
            response.setUsername(member.getUser().getUsername());
            response.setEmail(member.getUser().getEmail());
        }
        response.setRoleInProject(member.getRoleInProject());
        response.setCreatedAt(member.getCreatedAt());
        response.setUpdatedAt(member.getUpdatedAt());
        return response;
    }
}

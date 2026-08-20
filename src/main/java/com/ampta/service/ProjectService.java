package com.ampta.service;

import com.ampta.dto.ProjectMemberRequest;
import com.ampta.dto.ProjectMemberResponse;
import com.ampta.dto.ProjectRequest;
import com.ampta.dto.ProjectResponse;
import com.ampta.entity.Project;
import com.ampta.entity.ProjectMember;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(ProjectRequest request);

    List<ProjectResponse> getAllProjects();

    ProjectResponse getProjectById(String projectId);

    ProjectMemberResponse addMemberToProject(String projectId, ProjectMemberRequest request);

    List<ProjectMemberResponse> getProjectMembers(String projectId);

}

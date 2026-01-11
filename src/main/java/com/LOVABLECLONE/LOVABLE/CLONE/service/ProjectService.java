package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectSummaryResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProjectService {
    List<ProjectSummaryResponse> getUserProjects();


    ProjectResponse getUserProjectsById(Long id);

    ProjectResponse createProject(ProjectRequest request);


    ProjectResponse updateProjects(Long id, ProjectRequest request);

    void deleteProject(Long id);
}

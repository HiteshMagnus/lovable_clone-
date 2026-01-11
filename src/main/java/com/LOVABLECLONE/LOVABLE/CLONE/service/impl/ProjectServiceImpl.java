package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectSummaryResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.Project;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMemberId;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;
import com.LOVABLECLONE.LOVABLE.CLONE.errors.ResourceNotFoundException;
import com.LOVABLECLONE.LOVABLE.CLONE.mapper.ProjectMapper;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectMemberRepository;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectRepository;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.UserRepsository;
import com.LOVABLECLONE.LOVABLE.CLONE.security.AuthUtil;
import com.LOVABLECLONE.LOVABLE.CLONE.service.ProjectService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
@Transactional
public class ProjectServiceImpl implements ProjectService {
    ProjectRepository projectRepository;
    UserRepsository userRepsository;
    ProjectMapper projectMapper;
    ProjectMemberRepository projectMemberRepository;
    AuthUtil authUtil;

    @Override
    public List<ProjectSummaryResponse> getUserProjects() {
        Long userId= authUtil.getCurrentUserid();
        var projects = projectRepository.findAllAccessibleByUser(userId);
        return projectMapper.toListOfProjectSummaryResponse(projects);
//        return projectRepository.findAllAccessibleByUser(userId).stream().map(projectMapper::toProjectSummaryResponse).collect(Collectors.toList());
    }

    @Override
    @PreAuthorize("@security.canViewProject(#projectId)")
    public ProjectResponse getUserProjectsById(Long projectId) {
        Long userId= authUtil.getCurrentUserid();
        Project project = projectRepository.findAccessibleProjectById(projectId,userId).orElseThrow(()->new ResourceNotFoundException("Project",userId.toString()));
       return projectMapper.toProjectResponse(project);
    }


    @Override
    public ProjectResponse createProject(ProjectRequest request) {
        Long userId= authUtil.getCurrentUserid();
        User owner = getUserbyID();
        //User owner = userRepsository.getReferenceById(userId);

        Project project = Project.builder().name(request.name()).isPublic(false).build();

        project =  projectRepository.save(project);
        ProjectMemberId projectMemberId = new ProjectMemberId(project.getId(), owner.getId());
        ProjectMember projectMember = ProjectMember.builder().id(projectMemberId).user(owner).
                projectrole(ProjectRole.OWNER).invitedAt(Instant.now()).exceptedAt(Instant.now()).project(project).build();

        projectMemberRepository.save(projectMember);
        System.out.println(project.getCreatedAt()+"Aaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaaa");
        System.out.println(project.getUpdatedAt());

        return projectMapper.toProjectResponse(project);
    }

    @Override
    @PreAuthorize("@security.canEditProject(#projectId)")
    public ProjectResponse updateProjects(Long id, ProjectRequest request) {
        Long userId= authUtil.getCurrentUserid();
        Project project = projectRepository.findAccessibleProjectById(id,userId).orElseThrow();
        project.setName(request.name());
        project = projectRepository.save(project);
        return projectMapper.toProjectResponse(project);
    }

    @Override
    public void  deleteProject(Long id) {
        Long userId= authUtil.getCurrentUserid();
        Project project = projectRepository.findAccessibleProjectById(id,userId).orElseThrow();
         project.setDeletedAt(Instant.now());
         projectRepository.save(project);

    }

    public User getUserbyID(){
        Long userId= authUtil.getCurrentUserid();

        return userRepsository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User",userId.toString()));
    }
}

package com.LOVABLECLONE.LOVABLE.CLONE.mapper;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.MemberResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.project.ProjectSummaryResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.Project;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectRepository;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProjectMapper {

    ProjectResponse toProjectResponse(Project project);
    ProjectSummaryResponse toProjectSummaryResponse(Project project);

    List<ProjectSummaryResponse> toListOfProjectSummaryResponse(List<Project> projects);



}

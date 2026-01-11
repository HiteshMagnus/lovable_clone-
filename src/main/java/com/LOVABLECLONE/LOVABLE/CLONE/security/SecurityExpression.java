package com.LOVABLECLONE.LOVABLE.CLONE.security;

import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectPermission;
import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component("security")
@RequiredArgsConstructor
public class SecurityExpression {

    private final ProjectMemberRepository projectMemberRepository;
    private final AuthUtil authUtil;

    public boolean haspermission(Long projectId,ProjectPermission permission ){
        Long userId = authUtil.getCurrentUserid();
        return projectMemberRepository.findRoleByProjectIdAndUserId(projectId,userId).
                map(projectRole -> projectRole.getPermissions().contains(permission))
                .orElse(false);
    }

    public boolean canViewProject(Long projectId){
        return haspermission(projectId,ProjectPermission.VIEW);
    }

    public boolean canEditProject(Long projectId){
        return haspermission(projectId,ProjectPermission.EDIT);
    }

    public boolean canDeleteProject(Long projectId){
        return haspermission(projectId,ProjectPermission.DELETE);
    }

    public boolean canManageMember(Long projectId){
        return haspermission(projectId,ProjectPermission.MANAGE_MEMBER);
    }

    public boolean canViewMember(Long projectId){
        return haspermission(projectId,ProjectPermission.VIEW_MEMBER);
    }

}

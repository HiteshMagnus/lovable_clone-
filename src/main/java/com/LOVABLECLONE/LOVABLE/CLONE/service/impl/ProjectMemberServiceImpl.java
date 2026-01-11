package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.InviteMemberRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.MemberResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.UpdateRoleRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.Project;

import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMemberId;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import com.LOVABLECLONE.LOVABLE.CLONE.errors.ResourceNotFoundException;
import com.LOVABLECLONE.LOVABLE.CLONE.mapper.ProjectMemberMapper;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectMemberRepository;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.ProjectRepository;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.UserRepsository;
import com.LOVABLECLONE.LOVABLE.CLONE.security.AuthUtil;
import com.LOVABLECLONE.LOVABLE.CLONE.service.ProjectMemberService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@RequiredArgsConstructor

@Transactional
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepsository userRepsository;
    AuthUtil authUtil;

    @Override
    @PreAuthorize("@security.canViewMember(#projectId)")
    public List<MemberResponse> getProjectMembers(Long projectId) {
        Long userId = authUtil.getCurrentUserid();
        Project project = getAccessibleprojectsbyId(projectId);

        return projectMemberRepository.findByIdProjectId(projectId).stream().map(projectMemberMapper::toProjectMemberResponseFromMember).toList();

    }

    @Override
    @PreAuthorize("@security.canManageMember(#projectId)")
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest request) {
        Long userId = authUtil.getCurrentUserid();
        Project project = getAccessibleprojectsbyId(projectId);

        User invitee = getUserbyUsername(request.username());

        if(invitee.getId().equals(userId)){
            throw new RuntimeException("Cannot invite yourself");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());

        if(projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("Member Already exsits");
        }

        ProjectMember member = ProjectMember.builder().id(projectMemberId).project(project).user(invitee).projectrole(request.role()).invitedAt(Instant.now()).build();
        projectMemberRepository.save(member);
        return projectMemberMapper.toProjectMemberResponseFromMember(member);
    }

    @Override
    @PreAuthorize("@security.canManageMember(#projectId)")
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateRoleRequest request) {
        Long userId = authUtil.getCurrentUserid();
        Project project = getAccessibleprojectsbyId(projectId);


        ProjectMemberId projectMemberId = new ProjectMemberId(projectId,memberId);
        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId).orElseThrow();
        projectMember.setProjectrole(request.role());
        projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    @PreAuthorize("@security.canManageMember(#projectId)")
    public void removeProjectMember(Long projectId, Long memberId) {
        Long userId = authUtil.getCurrentUserid();
        Project project = getAccessibleprojectsbyId(projectId);
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepository.existsById(projectMemberId)){
            throw new RuntimeException("Member does not exsist");
        }
         projectMemberRepository.deleteById(projectMemberId);
     }

     public Project getAccessibleprojectsbyId(Long projectId){
         Long userId = authUtil.getCurrentUserid();
        return   projectRepository.findAccessibleProjectById(projectId,userId).orElseThrow(()-> new ResourceNotFoundException("Project",projectId.toString()));
     }

     public User getUserbyUsername(String username){

        return userRepsository.findByusername(username).orElseThrow(()->new ResourceNotFoundException("User",username));
     }

}

package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.InviteMemberRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.MemberResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.UpdateRoleRequest;

import java.util.List;

public interface ProjectMemberService {
   List<MemberResponse> getProjectMembers(Long projectId);

     MemberResponse inviteMember(Long projectId, InviteMemberRequest request);

    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateRoleRequest request);

    void removeProjectMember(Long projectId, Long memberId);
}

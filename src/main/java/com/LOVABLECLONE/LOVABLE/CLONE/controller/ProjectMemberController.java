package com.LOVABLECLONE.LOVABLE.CLONE.controller;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.InviteMemberRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.MemberResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.UpdateRoleRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/members")
public class ProjectMemberController {
    private final ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getProjectMember(@PathVariable Long projectId){
        return ResponseEntity.ok(projectMemberService.getProjectMembers(projectId));
    }
    

    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(@PathVariable Long projectId, @Valid @RequestBody InviteMemberRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(projectMemberService.inviteMember(projectId,request));

    }


    @PatchMapping("/update/{memberId}")
        public ResponseEntity<MemberResponse> updateMemberRole(@PathVariable Long projectId,@PathVariable Long memberId, @Valid @RequestBody UpdateRoleRequest request){

           return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId, memberId,request));
    }

    @DeleteMapping("/delete/{memberId}")
    public ResponseEntity<Void> removeMember(@PathVariable Long projectId,@PathVariable Long memberId){

        projectMemberService.removeProjectMember(projectId, memberId);
        return ResponseEntity.noContent().build();
    }
}

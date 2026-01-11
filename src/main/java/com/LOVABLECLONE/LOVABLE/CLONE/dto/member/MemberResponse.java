package com.LOVABLECLONE.LOVABLE.CLONE.dto.member;

import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;

import java.time.Instant;

public record MemberResponse(Long id , String username, String name, ProjectRole role, Instant invitedAt) {
}

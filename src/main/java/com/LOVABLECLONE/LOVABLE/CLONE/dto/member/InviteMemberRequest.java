package com.LOVABLECLONE.LOVABLE.CLONE.dto.member;

import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;


public record InviteMemberRequest(@Email @NotBlank String username, @NotNull ProjectRole role) {
}

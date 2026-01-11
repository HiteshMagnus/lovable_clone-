package com.LOVABLECLONE.LOVABLE.CLONE.dto.member;

import com.LOVABLECLONE.LOVABLE.CLONE.entity.Project;
import com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectRole;
import jakarta.validation.constraints.NotNull;

public record UpdateRoleRequest(@NotNull ProjectRole role) {
}

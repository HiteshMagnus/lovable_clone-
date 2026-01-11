package com.LOVABLECLONE.LOVABLE.CLONE.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum ProjectPermission {
    VIEW("project:view"),
    EDIT("project:edit"),
    DELETE("project:delete"),
    MANAGE_MEMBER("project_members:manage"),
    VIEW_MEMBER("project_members:view");

    private final String value;
}

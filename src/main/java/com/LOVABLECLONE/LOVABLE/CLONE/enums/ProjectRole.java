package com.LOVABLECLONE.LOVABLE.CLONE.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import static com.LOVABLECLONE.LOVABLE.CLONE.enums.ProjectPermission.*;

import java.util.Set;
@RequiredArgsConstructor
@Getter
public enum ProjectRole {

    EDITOR(VIEW,EDIT,DELETE,VIEW_MEMBER),
    VIEWER(Set.of(VIEW, VIEW_MEMBER)),
    OWNER(Set.of(VIEW,MANAGE_MEMBER,DELETE,EDIT,VIEW_MEMBER));

    ProjectRole(ProjectPermission... permissions) {
        this.permissions = Set.of(permissions);
    }

    private final Set<ProjectPermission> permissions;
}

package com.LOVABLECLONE.LOVABLE.CLONE.mapper;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.member.MemberResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.ProjectMember;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProjectMemberMapper {


    @Mapping(target = "role", constant = "OWNER")
    MemberResponse toProjectMemberResponseFromOwner(User owner);

    @Mapping(target = "id", source = "user.id")
    @Mapping(target = "username", source = "user.username")
    @Mapping(target = "name", source = "user.name")
    @Mapping(target = "role", source = "projectrole")
   MemberResponse toProjectMemberResponseFromMember(ProjectMember projectMember);
}

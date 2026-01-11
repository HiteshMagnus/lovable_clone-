package com.LOVABLECLONE.LOVABLE.CLONE.mapper;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.UserProfileResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserProfleMapper {

    UserProfileResponse touserProfileresponse(User user);

}

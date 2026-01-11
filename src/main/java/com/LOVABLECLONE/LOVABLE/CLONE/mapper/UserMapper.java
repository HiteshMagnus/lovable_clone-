package com.LOVABLECLONE.LOVABLE.CLONE.mapper;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.AuthResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.SignupRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupRequest signupRequest);
}

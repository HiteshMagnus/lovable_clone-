package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.UserProfileResponse;

public interface UserService {
    UserProfileResponse getProfile(Long userId);
}

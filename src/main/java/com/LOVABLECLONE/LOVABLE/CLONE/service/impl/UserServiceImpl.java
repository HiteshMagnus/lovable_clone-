package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.UserProfileResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PlanLimitResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.UsageTodayResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.errors.ResourceNotFoundException;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.UserRepsository;
import com.LOVABLECLONE.LOVABLE.CLONE.service.UsageService;
import com.LOVABLECLONE.LOVABLE.CLONE.service.UserService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService, UserDetailsService {

    UserRepsository userRepsository;

    @Override
    public UserProfileResponse getProfile(Long userId) {
        return null;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepsository.findByusername(username).orElseThrow(() -> new ResourceNotFoundException("User", username));
    }
}

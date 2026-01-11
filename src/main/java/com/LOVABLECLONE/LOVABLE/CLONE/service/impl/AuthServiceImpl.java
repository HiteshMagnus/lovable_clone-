package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.AuthResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.LoginRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.SignupRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import com.LOVABLECLONE.LOVABLE.CLONE.errors.BadRequestException;
import com.LOVABLECLONE.LOVABLE.CLONE.mapper.UserMapper;
import com.LOVABLECLONE.LOVABLE.CLONE.mapper.UserProfleMapper;
import com.LOVABLECLONE.LOVABLE.CLONE.repository.UserRepsository;
import com.LOVABLECLONE.LOVABLE.CLONE.security.AuthUtil;
import com.LOVABLECLONE.LOVABLE.CLONE.service.AuthService;
import jakarta.transaction.Transactional;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@FieldDefaults(makeFinal = true,level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    UserRepsository userRepsository;
    UserMapper userMapper;
    PasswordEncoder passwordEncoder;
    UserProfleMapper userProfleMapper;
    AuthUtil authUtil;
    AuthenticationManager authenticationManager;


    @Override
    public AuthResponse signup(SignupRequest request) {
        userRepsository.findByusername(request.username()).ifPresent(user-> {throw new BadRequestException("User already exists "+ request.username());});
       User user =  userMapper.toEntity(request);


        System.out.println(request.password());
        user.setPassword(passwordEncoder.encode(request.password()));
        System.out.println(user.getPassword());
        userRepsository.save(user);
        String token = authUtil.generateAccessToken(user);

        return new AuthResponse(token, userProfleMapper.touserProfileresponse(user));
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(),request.password()));

                User user =(User) authentication.getPrincipal();
        String token = authUtil.generateAccessToken(user);

        return new AuthResponse(token, userProfleMapper.touserProfileresponse(user));
    }
}

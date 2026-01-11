package com.LOVABLECLONE.LOVABLE.CLONE.security;


import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;
import com.sun.security.auth.UserPrincipal;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.ArrayList;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class AuthUtil {
    @Value("${jwt.secret-key}")
    private String jwtSecretKey;



    public SecretKey getsecretKey(){
        return Keys.hmacShaKeyFor(jwtSecretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateAccessToken(User user){
        return Jwts.builder().subject(user.getUsername()).claim("userId", user.getId().toString())
                .issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+1000 * 60*10))
                .signWith(getsecretKey()).compact();
    }

    public JwtUserPrincipal verifyAccessToken(String token){
        Claims claims = Jwts.parser().verifyWith(getsecretKey()).build()
                .parseSignedClaims(token).getPayload();
        Long userId = Long.parseLong(claims.get("userId",String.class));
        String username = claims.getSubject();
        return new JwtUserPrincipal(userId,username,new ArrayList<>());
    }

    public Long getCurrentUserid(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if(authentication == null || !(authentication.getPrincipal() instanceof  JwtUserPrincipal)){
            throw new AuthenticationCredentialsNotFoundException("No JWT Found");
        }

        return ((JwtUserPrincipal) authentication.getPrincipal()).userId();
       // return userPrincipal.userId();  used by anui
    }


}

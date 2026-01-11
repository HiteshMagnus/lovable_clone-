package com.LOVABLECLONE.LOVABLE.CLONE.dto.project;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.UserProfileResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.entity.User;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collector;

public record ProjectResponse(Long id, String name, Instant createdAt, Instant updatedAt) {

}

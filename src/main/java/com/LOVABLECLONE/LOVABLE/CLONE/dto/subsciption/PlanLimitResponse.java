package com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption;

public record PlanLimitResponse(String planName, Integer maxTokensPerDay, Integer maxProjects, boolean unlimitedAi) {
}

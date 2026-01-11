package com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption;

import java.time.Instant;

public record SubscriptionResponse(
        PlanResponse plan,
        String status,
        Instant periodEnd,
        Long tokenUsedthiscycle
) {
}

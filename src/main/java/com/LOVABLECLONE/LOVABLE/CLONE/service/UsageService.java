package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PlanLimitResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.UsageTodayResponse;
import org.jspecify.annotations.Nullable;

public interface UsageService {
    UsageTodayResponse getTodayUsage(Long userId) ;

    PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}

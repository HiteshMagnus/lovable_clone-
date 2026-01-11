package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PlanLimitResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.UsageTodayResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.service.UsageService;
import org.springframework.stereotype.Service;

@Service
public class UsageServiceImpl implements UsageService {
    @Override
    public UsageTodayResponse getTodayUsage(Long userId) {
        return null;
    }

    @Override
    public PlanLimitResponse getCurrentSubscriptionLimitsOfUser(Long userId) {
        return null;
    }
}

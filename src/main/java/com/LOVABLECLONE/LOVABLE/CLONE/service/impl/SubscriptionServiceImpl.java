package com.LOVABLECLONE.LOVABLE.CLONE.service.impl;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.CheckoutResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PortalResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.SubscriptionResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.service.SubscriptionService;
import org.springframework.stereotype.Service;

@Service
public class SubscriptionServiceImpl  implements SubscriptionService {
    @Override
    public SubscriptionResponse getCurrentSubscription(Long userId) {
        return null;
    }

    @Override
    public CheckoutResponse createChecoutSessionUrl(CheckoutResponse request, Long userId) {
        return null;
    }

    @Override
    public PortalResponse openCustomerPortal(Long userId) {
        return null;
    }
}

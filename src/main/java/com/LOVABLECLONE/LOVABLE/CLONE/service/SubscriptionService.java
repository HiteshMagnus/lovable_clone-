package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.CheckoutResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PortalResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.SubscriptionResponse;
import org.jspecify.annotations.Nullable;

public interface SubscriptionService {
     SubscriptionResponse getCurrentSubscription(Long userId) ;

    CheckoutResponse createChecoutSessionUrl(CheckoutResponse request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}

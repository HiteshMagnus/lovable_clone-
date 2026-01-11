package com.LOVABLECLONE.LOVABLE.CLONE.controller;


import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.CheckoutResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PlanResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.PortalResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.subsciption.SubscriptionResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.service.PlanService;
import com.LOVABLECLONE.LOVABLE.CLONE.service.SubscriptionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BillingController {

 private final PlanService planService;
 private final SubscriptionService subscriptionService;


 @GetMapping("/api/plans")
    public ResponseEntity<List<PlanResponse>> getAllPlans(){
     return ResponseEntity.ok(planService.getAllActivePlans());
 }

 @GetMapping("/api/subscriptions")
    public ResponseEntity<SubscriptionResponse> getMySubscription(){
     Long userId = 1L;
     return ResponseEntity.ok(subscriptionService.getCurrentSubscription(userId));
 }

 @PostMapping("/api/stripe/checkout")
    public ResponseEntity<CheckoutResponse> createCheckoutResponse(@RequestBody CheckoutResponse request){
     Long userId = 1L;
     return ResponseEntity.ok(subscriptionService.createChecoutSessionUrl(request,userId));
 }

 @PostMapping("/api/stripe/portal")
    public ResponseEntity<PortalResponse> openCustomerPortal(){
     Long userId = 1L;
     return ResponseEntity.ok(subscriptionService.openCustomerPortal(userId));
 }
}

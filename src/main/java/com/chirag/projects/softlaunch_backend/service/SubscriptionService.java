package com.chirag.projects.softlaunch_backend.service;

import com.chirag.projects.softlaunch_backend.dto.subscription.CheckoutRequest;
import com.chirag.projects.softlaunch_backend.dto.subscription.CheckoutResponse;
import com.chirag.projects.softlaunch_backend.dto.subscription.PortalResponse;
import com.chirag.projects.softlaunch_backend.dto.subscription.SubscriptionResponse;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);

    CheckoutResponse createCheckoutSessionUrl(CheckoutRequest request, Long userId);

    PortalResponse openCustomerPortal(Long userId);
}
